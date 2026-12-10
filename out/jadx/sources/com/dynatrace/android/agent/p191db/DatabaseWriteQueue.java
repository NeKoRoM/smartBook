package com.dynatrace.android.agent.p191db;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import java.util.LinkedList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes14.dex */
public final class DatabaseWriteQueue extends Thread {

    /* JADX INFO: renamed from: d */
    private static volatile DatabaseWriteQueue f68786d;

    /* JADX INFO: renamed from: b */
    private BlockingQueue f68788b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: c */
    private static final String f68785c = Global.f68522a + "DatabaseWriteQueue";

    /* JADX INFO: renamed from: f */
    private static AtomicBoolean f68787f = new AtomicBoolean(false);

    /* JADX INFO: loaded from: classes11.dex */
    public static class DatabaseRecord {

        /* JADX INFO: renamed from: a */
        public String f68789a;

        /* JADX INFO: renamed from: b */
        public String f68790b;

        /* JADX INFO: renamed from: c */
        public Session f68791c;

        /* JADX INFO: renamed from: d */
        public int f68792d;

        /* JADX INFO: renamed from: e */
        public long f68793e;

        /* JADX INFO: renamed from: f */
        public int f68794f;

        /* JADX INFO: renamed from: g */
        public String f68795g;

        public DatabaseRecord(String str, String str2, Session session, int i3, long j3, int i4, String str3) {
            this.f68789a = str;
            this.f68790b = str2;
            this.f68791c = session;
            this.f68792d = i3;
            this.f68793e = j3;
            this.f68794f = i4;
            this.f68795g = str3;
        }
    }

    private DatabaseWriteQueue() {
        setName(f68785c);
    }

    /* JADX INFO: renamed from: c */
    public static DatabaseWriteQueue m61352c() {
        if (f68786d == null) {
            synchronized (DatabaseWriteQueue.class) {
                try {
                    if (f68786d == null) {
                        f68786d = new DatabaseWriteQueue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f68786d;
    }

    /* JADX INFO: renamed from: a */
    public void m61353a(DatabaseRecord databaseRecord) {
        this.f68788b.add(databaseRecord);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m61354b() {
        try {
            LinkedList linkedList = new LinkedList();
            DatabaseRecord databaseRecord = (DatabaseRecord) this.f68788b.poll();
            while (databaseRecord != null) {
                linkedList.add(databaseRecord);
                databaseRecord = (DatabaseRecord) this.f68788b.poll();
            }
            if (!linkedList.isEmpty()) {
                Core.f68424g.m61349k(linkedList, AdkSettings.m60857e().m60861f());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m61355d() {
        f68787f.set(false);
        synchronized (DatabaseWriteQueue.class) {
            f68786d = null;
        }
        if (isAlive()) {
            try {
                join(1000L);
            } catch (InterruptedException e3) {
                if (Global.f68523b) {
                    Utility.m61511t(f68785c, e3.toString());
                }
            }
            if (isAlive() && Global.f68523b) {
                Utility.m61509r(f68785c, "could not stop thread " + getName());
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (Global.f68523b) {
            Utility.m61509r(f68785c, "Database write queue running ...");
        }
        while (f68787f.get()) {
            try {
                Thread.sleep(250L);
                m61354b();
            } catch (Exception e3) {
                if (Global.f68523b) {
                    Utility.m61512u(f68785c, e3.toString(), e3);
                    return;
                }
                return;
            }
        }
    }

    @Override // java.lang.Thread
    public void start() {
        if (f68787f.get()) {
            return;
        }
        f68787f.set(true);
        super.start();
    }
}
