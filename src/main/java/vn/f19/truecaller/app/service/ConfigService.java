package vn.f19.truecaller.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.common.Constant;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.ConfigDto;
import vn.f19.truecaller.app.domain.dto.ConfigFilter;
import vn.f19.truecaller.app.domain.entity.Config;
import vn.f19.truecaller.app.domain.mapper.ConfigMapper;
import vn.f19.truecaller.app.repository.ConfigRepository;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ConfigService {

    private final ConfigRepository configRepository;
    private final ConfigMapper configMapper;

    public PagingResponse<ConfigDto> getConfigs(ConfigFilter configFilter) {
        Page<Config> page = configRepository.search(configFilter, configFilter.getPageable());
        return new PagingResponse<>(page, configMapper.toDto(page.getContent()));
    }

    public ConfigDto getById(UUID id) {
        Config config = findById(id);
        return configMapper.toDto(config);
    }

    @CacheEvict(value = Constant.CACHE_NAME.CONFIG, key = "#configRequest.key", cacheManager = Constant.CACHE_MANAGER.LONG_TIME)
    public UUID save(ConfigDto configRequest) {
        boolean isUpdate = configRequest.getId() != null;
        Config config;
        if (isUpdate) {
            config = findById(configRequest.getId());
            configMapper.partialUpdate(config, configRequest);
        } else {
            config = configMapper.toEntity(configRequest);
        }
        configRepository.save(config);
        return config.getId();
    }

    public void changeStatus(UUID id) {
        Config config = findById(id);
        config.setStatus(Status.changeStatus(config.getStatus()));
        configRepository.save(config);
    }

    public void delete(UUID id) {
        Config config = findById(id);
        config.setStatus(Status.getDeleted());
        configRepository.save(config);
    }

    public Set<String> getKeys() {
        return configRepository.getKeysExcludeStatus(Status.DELETED);
    }

    public ConfigDto getByKey(String key) {
        return configMapper.toDto(findByKey(key));
    }

    @Cacheable(value = Constant.CACHE_NAME.CONFIG, key = "#key", cacheManager = Constant.CACHE_MANAGER.LONG_TIME)
    public String getValOfKey(String key) {
        return configMapper.toDto(findByKey(key)).getValue();
    }

    private Config findById(UUID id) {
        return configRepository.findById(id).orElseThrow(()-> new NotFoundException("Config not found"));
    }

    private Config findByKey(String key) {
        return configRepository.findByKey(key).orElseThrow(()-> new NotFoundException("Config not found"));
    }
}
