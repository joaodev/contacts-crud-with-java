package br.com.joaodev.contacts;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public abstract class Record implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String phoneNumber;
    protected LocalDateTime creationTime;
    protected LocalDateTime lastEditTime;
    protected boolean isPerson;

    public Record(String phoneNumber) {
        setPhoneNumber(phoneNumber);
        this.creationTime = LocalDateTime.now();
        this.lastEditTime = LocalDateTime.now();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (isValidPhone(phoneNumber)) {
            this.phoneNumber = phoneNumber;
        } else {
            System.out.println("Wrong number format!");
            this.phoneNumber = "";
        }
    }

    public boolean hasNumber() {
        return !phoneNumber.isEmpty();
    }

    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    public LocalDateTime getLastEditTime() {
        return lastEditTime;
    }

    public void updateLastEdit() {
        this.lastEditTime = LocalDateTime.now();
    }

    public boolean isPerson() {
        return isPerson;
    }

    public abstract String getDisplayName();

    public abstract List<String> getEditableFields();

    public abstract void setField(String field, String value);

    public abstract String getField(String field);

    public abstract String getSearchableString();

    private boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        phone = phone.trim();
        boolean hasPlus = phone.startsWith("+");
        if (hasPlus) {
            phone = phone.substring(1);
        }
        // Check for parentheses
        int openCount = phone.length() - phone.replace("(", "").length();
        int closeCount = phone.length() - phone.replace(")", "").length();
        if (openCount != closeCount || openCount > 1) {
            return false;
        }
        boolean hasParen = openCount == 1;
        int parenGroupIndex = -1;
        // Split by space or dash
        String[] groups = phone.split("[ -]+");
        for (int i = 0; i < groups.length; i++) {
            String g = groups[i];
            if (g.contains("(") || g.contains(")")) {
                if (parenGroupIndex != -1) {
                    return false; // more than one paren group
                }
                parenGroupIndex = i;
                if (!g.startsWith("(") || !g.endsWith(")")) {
                    return false;
                }
                String content = g.substring(1, g.length() - 1);
                if (content.isEmpty()) {
                    return false;
                }
                if (!content.matches("[a-zA-Z0-9]+")) {
                    return false;
                }
                int minLen = (i == 0) ? 1 : 2;
                if (content.length() < minLen) {
                    return false;
                }
            } else {
                if (!g.matches("[a-zA-Z0-9]+")) {
                    return false;
                }
                int minLen = (i == 0) ? 1 : 2;
                if (g.length() < minLen) {
                    return false;
                }
            }
        }
        return true;
    }
}
