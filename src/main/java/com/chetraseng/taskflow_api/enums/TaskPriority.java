package com.chetraseng.taskflow_api.enums;

public enum TaskPriority {

  LOW("low"),
  MEDIUM("medium"),
  HIGH("high");

  private final String name;

  TaskPriority(String name) {
    this.name = name;
  }

  public String getPriority() {
    return name;
  }
}
