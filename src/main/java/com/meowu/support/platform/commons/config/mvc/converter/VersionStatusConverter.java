package com.meowu.support.platform.commons.config.mvc.converter;

import com.google.gson.*;
import com.meowu.starter.commons.utils.adapter.TypeAdapter;
import com.meowu.support.cli.commons.enums.VersionStatus;
import jakarta.persistence.AttributeConverter;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.convert.converter.Converter;

import java.lang.reflect.Type;
import java.util.Objects;

public class VersionStatusConverter implements AttributeConverter<VersionStatus, String>, Converter<String, VersionStatus>, TypeAdapter<VersionStatus>{

    @Override
    public String convertToDatabaseColumn(VersionStatus status){
        return Objects.isNull(status) ? null : status.getCode();
    }

    @Override
    public VersionStatus convertToEntityAttribute(String code){
        return StringUtils.isBlank(code) ? null : VersionStatus.getByCode(code);
    }

    @Override
    public VersionStatus convert(String code){
        return StringUtils.isBlank(code) ? null : VersionStatus.getByCode(code);
    }

    @Override
    public Type getType(){
        return VersionStatus.class;
    }

    @Override
    public VersionStatus deserialize(JsonElement element, Type type, JsonDeserializationContext context) throws JsonParseException{
        return Objects.isNull(element) ? null : VersionStatus.getByCode(element.getAsJsonPrimitive().getAsString());
    }

    @Override
    public JsonElement serialize(VersionStatus status, Type type, JsonSerializationContext context){
        return Objects.isNull(status) ? null : new JsonPrimitive(status.getCode());
    }
}
