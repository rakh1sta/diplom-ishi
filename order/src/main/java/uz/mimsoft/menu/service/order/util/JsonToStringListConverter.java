package uz.mimsoft.menu.service.order.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.r2dbc.postgresql.codec.Json;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

@ReadingConverter
public class JsonToStringListConverter implements Converter<Json, List<String>> {

  private static final Logger logger = LogManager.getLogger("JsonToListConverter");

  private final ObjectMapper objectMapper;

  public JsonToStringListConverter(Jackson2ObjectMapperBuilder objectMapper) {
    this.objectMapper = objectMapper.build();
  }

  @Override
  public List<String> convert(Json json) {
    if (json == null) {
      return new ArrayList<>();
    }
    try {
      return objectMapper.readValue(json.asString(), new TypeReference<>() {});
    } catch (IOException e) {
      logger.error("Problem while parsing JSON: {}", json, e);
    }
    return new ArrayList<>();
  }
}
