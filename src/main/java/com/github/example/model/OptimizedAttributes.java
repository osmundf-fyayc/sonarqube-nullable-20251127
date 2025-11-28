package com.github.example.model;

import com.github.example.mongo.Attribute;
import java.util.List;

public record OptimizedAttributes(List<Attribute> attributes) implements AttributeSource {}
