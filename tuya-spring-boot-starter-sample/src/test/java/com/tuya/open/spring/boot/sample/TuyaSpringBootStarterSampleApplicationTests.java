package com.tuya.open.spring.boot.sample;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.tuya.connector.api.config.Configuration;
import com.tuya.connector.open.messaging.autoconfig.MessageProperties;
import com.tuya.connector.spring.boot.autoconfigure.ConnectorProperties;
import com.tuya.open.spring.boot.sample.ability.api.DeviceConnector;
import com.tuya.open.spring.boot.sample.ability.model.Device;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;

import javax.annotation.Resource;

import java.util.ArrayList;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class TuyaSpringBootStarterSampleApplicationTests {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private Configuration configuration;

    @Autowired
    private Environment environment;

    @Autowired
    private MessageProperties messageProperties;

    @Resource
    private DeviceConnector deviceConnector;


}