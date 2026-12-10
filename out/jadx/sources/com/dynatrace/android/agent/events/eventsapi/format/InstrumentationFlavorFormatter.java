package com.dynatrace.android.agent.events.eventsapi.format;

import com.dynatrace.android.agent.conf.InstrumentationFlavor;

/* JADX INFO: loaded from: classes9.dex */
public class InstrumentationFlavorFormatter implements Formatter<InstrumentationFlavor, String> {

    /* JADX INFO: renamed from: com.dynatrace.android.agent.events.eventsapi.format.InstrumentationFlavorFormatter$1 */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class C70281 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f68836a;

        static {
            int[] iArr = new int[InstrumentationFlavor.values().length];
            f68836a = iArr;
            try {
                iArr[InstrumentationFlavor.CORDOVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68836a[InstrumentationFlavor.XAMARIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68836a[InstrumentationFlavor.FLUTTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68836a[InstrumentationFlavor.REACT_NATIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f68836a[InstrumentationFlavor.PLAIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }
}
