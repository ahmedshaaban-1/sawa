module com.sawa.shared {
  requires transitive java.rmi;

  exports com.sawa.dto;
  exports com.sawa.rmi;
  exports com.sawa.model;
  exports com.sawa.exception;
}
