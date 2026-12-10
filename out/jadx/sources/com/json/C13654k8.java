package com.json;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.k8 */
/* JADX INFO: loaded from: classes8.dex */
public class C13654k8 {

    /* JADX INFO: renamed from: a */
    private a f100941a = a.NOT_READY;

    /* JADX INFO: renamed from: b */
    private ArrayList f100942b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private String f100943c;

    /* JADX INFO: renamed from: com.ironsource.k8$a */
    /* JADX INFO: loaded from: classes7.dex */
    enum a {
        NOT_READY,
        READY
    }

    public C13654k8(String str) {
        this.f100943c = str;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m95671a() {
        try {
            Object[] array = this.f100942b.toArray();
            for (int i3 = 0; i3 < array.length; i3++) {
                ((Runnable) array[i3]).run();
                array[i3] = null;
            }
            this.f100942b.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m95672a(Runnable runnable) {
        if (this.f100941a != a.READY) {
            this.f100942b.add(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m95673b() {
        this.f100941a = a.NOT_READY;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m95674c() {
        this.f100941a = a.READY;
    }
}
