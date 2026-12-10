package org.apache.commons.lang3.time;

import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.Range;
import org.apache.commons.lang3.math.NumberUtils;

/* JADX INFO: loaded from: classes13.dex */
public class DurationUtils {

    /* JADX INFO: renamed from: a */
    static final Range f185813a = Range.m163083a(NumberUtils.f185685u, NumberUtils.f185684t);

    /* JADX INFO: renamed from: org.apache.commons.lang3.time.DurationUtils$1 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C257651 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f185814a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f185814a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f185814a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f185814a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f185814a[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f185814a[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f185814a[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f185814a[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }
}
