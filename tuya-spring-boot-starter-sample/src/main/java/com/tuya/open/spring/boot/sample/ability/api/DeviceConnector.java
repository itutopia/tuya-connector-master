package com.tuya.open.spring.boot.sample.ability.api;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.sun.org.apache.xpath.internal.objects.XString;
import com.tuya.connector.api.annotations.*;
import com.tuya.open.spring.boot.sample.ability.model.Device;

import java.util.HashMap;
import java.util.Map;

/**
 * <p> TODO
 *
 * @author @author qiufeng.yu@tuya.com
 * @since 2021/4/1 10:10 下午
 */
public interface DeviceConnector {

    @GET("/v1.0/devices/{device_id}")
    Device getById(@Path("device_id") String deviceId);

    @PUT("/v1.0/iot-03/devices/{device_id}")
    Boolean update(@Path("device_id") String deviceId, @Body Device device);

    @POST("/v1.0/devices/{device_id}/commands")
    Boolean commands(@Path("device_id") String deviceId, @Body Map<String, Object> commands);

    @GET("/v1.1/iot-03/devices/{device_id}")
    JSONObject getDevices(@Path("device_id") String deviceId);

    @GET("/v1.0/devices/{device_id}")
    JSONObject parseIpcPic(@Path("device_id") String deviceId, @Query("bucket") String bucket, @Query("file_path") String filePath);

    @POST("/v1.0/homes/{home_id}/scenes")
    String creatsence(@Path("home_id") String home_id, @Body HashMap<String, Object> map);

    @POST("/v1.0/homes/{home_id}/automations")
    String creatauto(@Path("home_id") String home_id, @Body HashMap<String, Object> map);

    @GET("/v1.0/devices/{device_id}/logs")
    JSONObject log(@Path("device_id") String deviceId, @Query("type") String type, @Query("start_time") String start_time, @Query("end_time") String end_time, @Query("size") String size);

    @GET("/v1.0/users/{uid}/devices")
    JSONArray getdeviceids(@Path("uid") String uid, @Query("page_no") Integer page_no, @Query("page_size") Integer page_size);

    @GET("/v1.1/iot-03/locations/ip")
    JSONObject getip(@Query("ip") String ip);

    @GET("/v2.0/iot-03/weather/current")
    JSONObject getweather(@Query("lat") String lat, @Query("lon") String lon);

    @GET("/v1.2/iot-03/devices")
    JSONObject getasset();

    @GET("/v1.0/iot-03/energy/{energy_type}/devices/statistics-trend")
    JSONArray getConsumption(@Path("energy_type") String energy_type, @Query("energy_action") String energy_action, @Query("statistics_type") String statistics_type, @Query("start_time") String start_time, @Query("end_time") String end_time, @Query("device_id") String device_id);

    @GET("/v1.0/devices/{dev_id}/statistics/quarters")
    JSONObject getStatistic(@Path("dev_id") String dev_id, @Query("code") String code, @Query("start_minute") String start_minute, @Query("end_minute") String end_minute,@Query("stat_type") String stat_type);
}