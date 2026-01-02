package biz.pacifish.qrcreator.models;

import lombok.Data;

import java.util.List;

@Data
public class VCard {
    private String version;
    private String title;
    private String name;
    private String surname;
    private String organisation;
    private String organisationTitle;
    private String url;
    private Contact email;
    private List<Contact> contacts;
    private String note;


    public String getContacts() {
        StringBuffer contactsString = new StringBuffer("");

        this.contacts.forEach(contact -> {
            contactsString.append("TEL;"+contact.getType());
            if(contact.isPreferred()) {
                contactsString.append(";type=pref");
            }
            contactsString.append(":"+contact.getValue());
        });

        return contactsString.toString();
    }

}