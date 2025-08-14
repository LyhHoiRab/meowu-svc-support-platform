package com.meowu.support.platform.commons.config.mvc.converter;

import com.google.gson.*;
import com.meowu.starter.commons.utils.adapter.TypeAdapter;
import com.meowu.support.cli.commons.enums.RecordStatus;
import jakarta.persistence.AttributeConverter;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.convert.converter.Converter;

import java.lang.reflect.Type;
import java.util.Objects;

public class RecordStatusConverter implements AttributeConverter<RecordStatus, String>, Converter<String, RecordStatus>, TypeAdapter<RecordStatus>{

    @Override
    public String convertToDatabaseColumn(RecordStatus status){
        return Objects.isNull(status) ? null : status.getCode();
    }

    @Override
    public RecordStatus convertToEntityAttribute(String code){
        return StringUtils.isBlank(code) ? null : RecordStatus.getByCode(code);
    }

    @Override
    public RecordStatus convert(String code){
        return StringUtils.isBlank(code) ? null : RecordStatus.getByCode(code);
    }

    @Override
    public Type getType(){
        return RecordStatus.class;
    }

    @Override
    public RecordStatus deserialize(JsonElement element, Type type, JsonDeserializationContext context) throws JsonParseException{
        return Objects.isNull(element) ? null : RecordStatus.getByCode(element.getAsJsonPrimitive().getAsString());
    }

    @Override
    public JsonElement serialize(RecordStatus status, Type type, JsonSerializationContext context){
        return Objects.isNull(status) ? null : new JsonPrimitive(status.getCode());
    }
}
