package com.github.example.component;

import com.github.example.model.AttributeSource;
import com.github.example.model.OptimizedAttributes;
import com.github.example.mongo.Attribute;
import java.util.List;
import java.util.Objects;
import org.bson.Document;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.convert.PropertyValueConverter;
import org.springframework.data.convert.ValueConversionContext;

/** Converter for AttributeSource field in MongoDB documents. */
public class AttributeSourceConverter
    implements PropertyValueConverter<
        @NonNull AttributeSource, @NonNull List<Document>, @NonNull ValueConversionContext<?>> {

  /** {@inheritDoc} */
  @Override
  @Nullable
  public AttributeSource read(
      @Nullable List<Document> documents, @NonNull ValueConversionContext<?> context) {
    // Return null for null documents.
    if (documents == null) {
      return null;
    }

    // Convert to a list of attributes.
    final var attributes =
        documents.stream()
            .map(document -> context.read(document, Attribute.class))
            .filter(Objects::nonNull)
            .toList();

    // Return the attribute source.
    return new OptimizedAttributes(attributes);
  }

  /** {@inheritDoc} */
  @Override
  @Nullable
  public List<Document> write(
      @Nullable AttributeSource attributeSource, @NonNull ValueConversionContext<?> context) {
    // Return null for null attribute source.
    if (attributeSource == null) {
      return null;
    }

    // Define the attributes.
    final var attributes = attributeSource.attributes();

    // Return the list of documents.
    return attributes.stream()
        .map(attribute -> context.write(attribute, Document.class))
        .filter(Objects::nonNull)
        .toList();
  }
}
