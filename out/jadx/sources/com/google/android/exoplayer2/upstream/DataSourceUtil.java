package com.google.android.exoplayer2.upstream;

import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class DataSourceUtil {
    /* JADX INFO: renamed from: a */
    public static void m73287a(DataSource dataSource) {
        if (dataSource != null) {
            try {
                dataSource.close();
            } catch (IOException unused) {
            }
        }
    }
}
