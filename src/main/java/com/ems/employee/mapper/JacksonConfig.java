package com.ems.employee.mapper;

//import com.fasterxml.jackson.databind.DeserializationFeature;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.springframework.boot.web.servlet.converter.HttpMessageConverters;
//import org.springframework.boot.web.servlet.converter.HttpMessageConvertersCustomizer;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;

//@Configuration
public class JacksonConfig {

//    @Bean
//    public HttpMessageConvertersCustomizer convertersCustomizer() {
//        return (HttpMessageConverters converters) -> {
//            converters.getConverters().forEach(converter -> {
//                if (converter instanceof MappingJackson2HttpMessageConverter jsonConverter) {
//                    ObjectMapper mapper = jsonConverter.getObjectMapper();
//                    mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, true);
//                }
//            });
//        };
//    }
}
