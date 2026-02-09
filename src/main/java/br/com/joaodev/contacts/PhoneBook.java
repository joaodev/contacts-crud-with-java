package br.com.joaodev.contacts;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PhoneBook implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Record> records;
    private String filename;

    public PhoneBook(String filename) {
        this.filename = filename;
        if (filename != null) {
            load();
        } else {
            records = new ArrayList<>();
        }
    }

    public void add(Record record) {
        records.add(record);
        save();
    }

    public void remove(int index) {
        if (index >= 0 && index < records.size()) {
            records.remove(index);
            save();
        }
    }

    public void edit(int index, String field, String value) {
        if (index >= 0 && index < records.size()) {
            Record record = records.get(index);
            record.setField(field, value);
            record.updateLastEdit();
            save();
        }
    }

    public int count() {
        return records.size();
    }

    public void list() {
        for (int i = 0; i < records.size(); i++) {
            System.out.println((i + 1) + ". " + records.get(i).getDisplayName());
        }
    }

    public Record get(int index) {
        if (index >= 0 && index < records.size()) {
            return records.get(index);
        }
        return null;
    }

    public int indexOf(Record r) {
        return records.indexOf(r);
    }

    public List<Record> search(String query) {
        List<Record> results = new ArrayList<>();
        for (Record r : records) {
            if (r.getSearchableString().toLowerCase().contains(query.toLowerCase())) {
                results.add(r);
            }
        }
        return results;
    }

    private void load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            records = (List<Record>) ois.readObject();
        } catch (Exception e) {
            records = new ArrayList<>();
        }
    }

    public void save() {
        if (filename != null) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
                oos.writeObject(records);
            } catch (Exception e) {
                // ignore
            }
        }
    }
}
