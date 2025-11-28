package com.github.example.mongo;

import static java.util.Objects.requireNonNull;

import com.github.example.component.AttributeSourceConverter;
import com.github.example.model.AttributeSource;
import com.github.example.model.OptimizedAttributes;
import java.util.List;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.convert.ValueConverter;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 * Model for documents in the classification collection.
 *
 * @param id classification Id
 * @param attributes classification attribute source
 */
public record Classification(
    @Field("_id") @NonNull String id,
    @ValueConverter(AttributeSourceConverter.class) @NonNull AttributeSource attributes) {

  /**
   * The public constructor for nullable sources.
   *
   * @param id classification Id
   * @param attributes classification attribute source
   */
  public Classification(@Nullable String id, @Nullable AttributeSource attributes) {
    this.id = requireNonNull(id, "Classification Id not present.");
    this.attributes = attributes != null ? attributes : new OptimizedAttributes(List.of());
  }
}
