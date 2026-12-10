package com.google.gson.internal.sql;

import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import java.sql.Date;
import java.sql.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public final class SqlTypesSupport {

    /* JADX INFO: renamed from: a */
    public static final boolean f92938a;

    /* JADX INFO: renamed from: b */
    public static final DefaultDateTypeAdapter.DateType f92939b;

    /* JADX INFO: renamed from: c */
    public static final DefaultDateTypeAdapter.DateType f92940c;

    /* JADX INFO: renamed from: d */
    public static final TypeAdapterFactory f92941d;

    /* JADX INFO: renamed from: e */
    public static final TypeAdapterFactory f92942e;

    /* JADX INFO: renamed from: f */
    public static final TypeAdapterFactory f92943f;

    static {
        boolean z2;
        try {
            Class.forName("java.sql.Date");
            z2 = true;
        } catch (ClassNotFoundException unused) {
            z2 = false;
        }
        f92938a = z2;
        if (z2) {
            f92939b = new DefaultDateTypeAdapter.DateType<Date>(Date.class) { // from class: com.google.gson.internal.sql.SqlTypesSupport.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType
                /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                public Date mo87249d(java.util.Date date) {
                    return new Date(date.getTime());
                }
            };
            f92940c = new DefaultDateTypeAdapter.DateType<Timestamp>(Timestamp.class) { // from class: com.google.gson.internal.sql.SqlTypesSupport.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType
                /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                public Timestamp mo87249d(java.util.Date date) {
                    return new Timestamp(date.getTime());
                }
            };
            f92941d = SqlDateTypeAdapter.f92932b;
            f92942e = SqlTimeTypeAdapter.f92934b;
            f92943f = SqlTimestampTypeAdapter.f92936b;
            return;
        }
        f92939b = null;
        f92940c = null;
        f92941d = null;
        f92942e = null;
        f92943f = null;
    }
}
