package biz.pacifish.qrcreator.models;

import lombok.Data;

@Data
public class Contact {
    private String name;
    private String type;
    private String value;
    private boolean preferred;
}
