package org.k4security.poc.security202508;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

public final class ContactService {
    private static final class SingletonHelper {
        private static final ContactService INSTANCE = new ContactService();
//        static {
//            Gson g = new Gson();
//            try (InputStream is = new FileInputStream(RESOURCE_FILE_NAME)) {
//                BufferedReader br = new BufferedReader(new InputStreamReader(is));
//                String row = null;
//                while ((row = br.readLine()) != null) {
//                    ContactR r = g.fromJson(row, ContactR.class);
//                    INSTANCE.items.computeIfAbsent(r.uid(), k -> new ArrayList<ContactR>()).add(r);
//                    if (r.rid() >= INSTANCE.idGenerator.get()) {
//                        INSTANCE.idGenerator.set(r.rid() + 13);
//                    }
//                }
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//        }
    }

    private ContactService() {
    }

    public static ContactService getInstance() {
        return SingletonHelper.INSTANCE;
    }

//    private static final String RESOURCE_FILE_NAME = "d:/tmp/contacts.txt";
    private final AtomicLong idGenerator = new AtomicLong();
    private final Map<String,List<ContactR>> items = new Hashtable<String,List<ContactR>>();
//    private final Gson gson = new Gson();

    public void addContact(ContactR record) {
        Objects.requireNonNull(record);
        Objects.requireNonNull(record.uid());
        if (record.rid() < 0) {
            record = new ContactR(idGenerator.incrementAndGet(), record.name(), record.email(), record.phone(),
                    record.creatorEamil(), record.uid(), record.createdDate());
        }
        items.computeIfAbsent(record.uid(), k -> new ArrayList<ContactR>()).add(record);
        // Persistence
//        try (FileWriter fw = new FileWriter(new File(RESOURCE_FILE_NAME), true)) {
//            fw.write("\n");
//            fw.write(gson.toJson(record));
//        } catch (IOException ioe) {
//            ioe.printStackTrace();
//        }
    }

    public ContactR[] listContact(String uid) {
        List<ContactR> records = items.get(uid);
        if (records == null) {
            return new ContactR[0];
        } else {
            return records.toArray(new ContactR[0]);
        }
    }
}
