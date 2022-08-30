package com.skystudent.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.skystudent.dto.User;

import lombok.SneakyThrows;

@Component
public class StringToUserConverter implements Converter<String, User> {

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    @SneakyThrows
    public User convert(String source) {
        try {
			return objectMapper.readValue(source, User.class);
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
    }
}
