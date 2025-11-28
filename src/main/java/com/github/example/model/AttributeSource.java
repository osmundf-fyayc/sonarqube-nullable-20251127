package com.github.example.model;

import com.github.example.mongo.Attribute;
import java.util.List;

public interface AttributeSource {

  List<Attribute> attributes();
}
