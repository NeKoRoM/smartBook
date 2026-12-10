package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.mediation.MaxAdFormat;

/* JADX INFO: renamed from: com.applovin.impl.we */
/* JADX INFO: loaded from: classes14.dex */
public class C5240we {

    /* JADX INFO: renamed from: a */
    private a f60075a;

    /* JADX INFO: renamed from: b */
    private String f60076b;

    /* JADX INFO: renamed from: com.applovin.impl.we$a */
    /* JADX INFO: loaded from: classes.dex */
    public enum a {
        AD_UNIT_ID,
        AD_FORMAT,
        AD
    }

    private C5240we(a aVar, String str) {
        this.f60075a = aVar;
        this.f60076b = str;
    }

    /* JADX INFO: renamed from: a */
    public static C5240we m53487a(AbstractC4360fe abstractC4360fe) {
        String strM47982R = abstractC4360fe.m47982R();
        if (TextUtils.isEmpty(strM47982R)) {
            return null;
        }
        return new C5240we(a.AD, strM47982R);
    }

    /* JADX INFO: renamed from: a */
    public static C5240we m53488a(MaxAdFormat maxAdFormat) {
        String label = maxAdFormat.getLabel();
        if (TextUtils.isEmpty(label)) {
            return null;
        }
        return new C5240we(a.AD_FORMAT, label);
    }

    /* JADX INFO: renamed from: a */
    public static C5240we m53489a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new C5240we(a.AD_UNIT_ID, str);
    }

    /* JADX INFO: renamed from: a */
    public a m53490a() {
        return this.f60075a;
    }

    /* JADX INFO: renamed from: b */
    public String m53491b() {
        return this.f60076b;
    }
}
