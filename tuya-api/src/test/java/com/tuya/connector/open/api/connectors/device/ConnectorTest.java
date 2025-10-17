package com.tuya.connector.open.api.connectors.device;
import com.tuya.connector.api.config.ApiDataSource;
import com.tuya.connector.api.config.Configuration;
import com.tuya.connector.api.config.Logging;
import com.tuya.connector.api.core.ConnectorFactory;
import com.tuya.connector.api.core.DefaultConnectorFactory;
import com.tuya.connector.api.header.HeaderProcessor;
import com.tuya.connector.open.api.SecurityInfo;
import com.tuya.connector.open.api.context.TuyaContextManager;
import com.tuya.connector.open.api.header.TuyaHeaderProcessor;
import com.tuya.connector.open.api.model.Device;
import com.tuya.connector.open.api.token.TuyaTokenManager;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
@Slf4j
public class ConnectorTest {
    static DeviceConnector deviceConnector;
    static IndustryDeviceConnector industryDeviceConnector;
    String DEVICE_ID = "*********";

    static Configuration config;

    @BeforeAll
    static void init() {
        config = new Configuration();
        ApiDataSource dataSource = ApiDataSource.DEFAULT_BUILDER.build();
        dataSource.setBaseUrl("https://openapi.tuyacn.com");

        dataSource.setAk(SecurityInfo.AK);
        dataSource.setSk(SecurityInfo.SK);
        dataSource.setLoggingStrategy(Logging.Strategy.BASIC);
        dataSource.setAutoSetHeader(true);
        HeaderProcessor headerProcessor = new TuyaHeaderProcessor(config);
        dataSource.setHeaderProcessor(headerProcessor);

        dataSource.setContextManager(new TuyaContextManager(config));

        dataSource.setAutoRefreshToken(true);
        dataSource.setTokenManager(new TuyaTokenManager(config));

        config.setApiDataSource(dataSource);
        config.init();

        ConnectorFactory connectorFactory = new DefaultConnectorFactory(config);
        deviceConnector = connectorFactory.loadConnector(DeviceConnector.class);
        industryDeviceConnector = connectorFactory.loadConnector(IndustryDeviceConnector.class);
    }


    /**
     * 中文：zh
     * 英文：en
     */
    @Test
    void testLanguage() {
        config.getApiDataSource().setLang("zh-CN");
        Object ret1 = deviceConnector.getById(DEVICE_ID);
        log.info("中文语言请求结果: {}", ret1);

        config.getApiDataSource().setLang("en-US");
        Object ret2 = deviceConnector.getById(DEVICE_ID);
        log.info("English language result: {}", ret2);
    }


}
