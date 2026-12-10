package org.jose4j.jwa;

import org.jose4j.keys.KeyPersuasion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AlgorithmInfo implements Algorithm {

    /* JADX INFO: renamed from: a */
    protected final Logger f186351a = LoggerFactory.m165259i(getClass());

    /* JADX INFO: renamed from: b */
    private String f186352b;

    /* JADX INFO: renamed from: c */
    private String f186353c;

    /* JADX INFO: renamed from: d */
    private KeyPersuasion f186354d;

    /* JADX INFO: renamed from: e */
    private String f186355e;

    @Override // org.jose4j.jwa.Algorithm
    /* JADX INFO: renamed from: c */
    public String mo163893c() {
        return this.f186352b;
    }

    /* JADX INFO: renamed from: g */
    public String m163903g() {
        return this.f186353c;
    }

    /* JADX INFO: renamed from: h */
    public void m163904h(String str) {
        this.f186352b = str;
    }

    /* JADX INFO: renamed from: i */
    public void m163905i(String str) {
        this.f186353c = str;
    }

    /* JADX INFO: renamed from: j */
    public void m163906j(KeyPersuasion keyPersuasion) {
        this.f186354d = keyPersuasion;
    }

    /* JADX INFO: renamed from: k */
    public void m163907k(String str) {
        this.f186355e = str;
    }

    public String toString() {
        return getClass().getName() + "(" + this.f186352b + "|" + this.f186353c + ")";
    }
}
