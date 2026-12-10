package com.facebook.ads.redexgen.core;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8312Kq {
    public static byte[] A00;
    public static String[] A01 = {"WbJlBxxP9hhDyVkliYvNWFvleez5wFba", "Us5Q3ca4sjVLZknlXhQB6hWi1VD5Erza", "gJqO8U9bMVlcsLp5HSGrl2qXu5TMOPYV", "P57OBps6tL2979s4xCAUfWnFOcUQoKvX", "CjMQtwUDrO8ZQ06PzRRzPVuypWFQdtNK", "DynPiig1xYxCb14sB97Y7RAQimyT6aIC", "zcq0zXyldopis2WSYxgyl16P5Uge3oHA", "fUMP1AC"};
    public static final Package A02;
    public static final String A03;
    public static final String A04;
    public static final String A05;
    public static final Set<C9237Zs> A06;
    public static final AtomicReference<InterfaceC8319Kz> A07;
    public static final AtomicReference<InterfaceC8321L1> A08;

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{89, 54, 51, 57, 32, 40, 54, 51, 40, 56, 53, 61, 40, 62, 51, 40, 60, 50, 46, 57, 86, 83, 89, 64, 72, 88, 69, 94, 80, 94, 89, 86, 91, 72, 82, 79, 67, 69, 86, 68, Ascii.NAK, 122, Ascii.DEL, 117, 108, 100, 104, 122, 109, 126, Ascii.DEL, 100, 104, 111, 122, 111, 126, 100, Ascii.DEL, 122, 111, 122, 75, 121, 110, 125, 124, 56, 107, 108, 121, 108, 125, 56, 122, 109, 118, 124, 116, 125, 56, 113, 107, 56, 125, 117, 104, 108, 97, 57, Ascii.ETB, Ascii.NAK, 2, 41, 3, 2, Ascii.f52492US, Ascii.SUB, Ascii.SUB, Ascii.NAK, 36, Ascii.CAN, Ascii.ETB, Ascii.DC2, Ascii.f52488RS, Ascii.NAK, Ascii.f52489SI, 36, Ascii.f52489SI, Ascii.DC4, Ascii.DLE, Ascii.f52488RS, Ascii.NAK, 100, 104, 106, 41, 97, 102, 100, 98, 101, 104, 104, 108, 41, 102, 99, 116, 41, 110, 105, 115, 98, 117, 105, 102, 107, 41, 110, 119, 100, 41, 70, 114, 99, 110, 98, 105, 100, 98, 73, 98, 115, 112, 104, 117, 108, 85, 98, 106, 104, 115, 98, 70, 100, 115, 110, 113, 110, 115, 126, 109, 100, 107, 97, 105, 96, 80, 119, 108, 67, 106, 119, 87, 96, 118, 112, 105, 113, Ascii.f52489SI, 8, Ascii.f52484GS, Ascii.f52490SO, 8, 61, Ascii.f52492US, 8, Ascii.NAK, 10, Ascii.NAK, 8, 5, 3, 4, 17, 2, 4, 49, 19, 4, Ascii.f52481EM, 6, Ascii.f52481EM, 4, 9, 54, Ascii.f52492US, 2, 34, Ascii.NAK, 3, 5, Ascii.f52483FS, 4};
    }

    static {
        A07();
        A02 = C8312Kq.class.getPackage();
        A04 = A02 + A06(40, 22, 116);
        A03 = A02 + A06(0, 19, 56);
        A05 = A02 + A06(19, 21, 88);
        A06 = Collections.newSetFromMap(new WeakHashMap());
        A07 = new AtomicReference<>();
        A08 = new AtomicReference<>();
    }

    public static Intent A00(Intent intent) {
        Intent intentCloneFilter = intent.cloneFilter();
        intentCloneFilter.setFlags(intent.getFlags());
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(intent.getExtras());
        intentCloneFilter.putExtra(A05, parcelObtain.marshall());
        parcelObtain.recycle();
        return intentCloneFilter;
    }

    public static Intent A01(Intent intent, ClassLoader classLoader) {
        Intent intentCloneFilter = intent.cloneFilter();
        intentCloneFilter.setFlags(intent.getFlags());
        Bundle audienceNetworkActivityBundle = new Bundle();
        Parcel parcelObtain = Parcel.obtain();
        byte[] byteArrayExtra = intent.getByteArrayExtra(A05);
        if (byteArrayExtra != null) {
            parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
            parcelObtain.setDataPosition(0);
            audienceNetworkActivityBundle = parcelObtain.readBundle(classLoader);
            parcelObtain.recycle();
        }
        intentCloneFilter.putExtras(audienceNetworkActivityBundle);
        return intentCloneFilter;
    }

    public static Bundle A02(Bundle bundle, ClassLoader classLoader) {
        Parcel parcelObtain = Parcel.obtain();
        byte[] byteArray = bundle.getByteArray(A04);
        if (byteArray != null) {
            parcelObtain.unmarshall(byteArray, 0, byteArray.length);
            parcelObtain.setDataPosition(0);
            Bundle bundle2 = parcelObtain.readBundle(classLoader);
            if (A01[2].charAt(4) != '8') {
                throw new RuntimeException();
            }
            A01[7] = "Zue8yRDoBrDWRSev";
            parcelObtain.recycle();
            return bundle2;
        }
        throw new IllegalStateException(A06(62, 28, 87));
    }

    public static C9237Zs A03(Intent intent) {
        String stringExtra = intent.getStringExtra(A03);
        if (stringExtra != null) {
            for (C9237Zs c9237Zs : A06) {
                String adId = c9237Zs.A0E().getId();
                if (stringExtra.equals(adId)) {
                    return c9237Zs;
                }
            }
            return null;
        }
        return null;
    }

    public static AdActivityIntent A04(C9237Zs c9237Zs) {
        AdActivityIntent adActivityIntent = new AdActivityIntent(c9237Zs.getApplicationContext(), A05());
        adActivityIntent.putExtra(A03, c9237Zs.A0E().getId());
        A06.add(c9237Zs);
        return adActivityIntent;
    }

    public static Class A05() {
        if (ProcessUtils.isRemoteRenderingProcess()) {
            try {
                return Class.forName(A06(113, 59, 72));
            } catch (ClassNotFoundException e3) {
                throw new RuntimeException(e3);
            }
        }
        return AudienceNetworkActivity.class;
    }

    public static void A08(Activity activity, Intent intent) throws C8310Ko {
        try {
            activity.startActivityForResult(intent, 0);
        } catch (ActivityNotFoundException e3) {
            throw new C8310Ko(e3);
        }
    }

    public static void A09(Bundle bundle, Bundle bundle2) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle2);
        bundle.putByteArray(A04, parcelObtain.marshall());
        parcelObtain.recycle();
    }

    public static void A0A(C9237Zs c9237Zs, AdActivityIntent adActivityIntent) throws C8310Ko {
        Context launchContext;
        Context applicationContext = c9237Zs.getApplicationContext();
        if (C8187Im.A2Q(c9237Zs) && (launchContext = c9237Zs.A0D()) != null) {
            applicationContext = launchContext;
            if ((adActivityIntent.getFlags() & DriveFile.MODE_READ_ONLY) == 268435456) {
                adActivityIntent.setFlags(adActivityIntent.getFlags() ^ DriveFile.MODE_READ_ONLY);
            }
        }
        try {
            if (ProcessUtils.isRemoteRenderingProcess()) {
                if (!A0J(c9237Zs, adActivityIntent)) {
                    c9237Zs.A0E().AFT();
                    return;
                }
                return;
            }
            applicationContext.startActivity(A00(adActivityIntent));
        } catch (ActivityNotFoundException e3) {
            throw new C8310Ko(e3);
        }
    }

    public static boolean A0B(Intent intent, Set<String> set) {
        Uri intentUri = intent.getData();
        if (intentUri == null) {
            return false;
        }
        String string = intentUri.toString();
        Iterator<String> it = set.iterator();
        do {
            boolean zHasNext = it.hasNext();
            if (A01[5].charAt(30) != 'I') {
                throw new RuntimeException();
            }
            A01[2] = "hOpA8yyYIRQLuX6WeWELRCriZfzSUGqk";
            if (!zHasNext) {
                return false;
            }
        } while (!string.startsWith(it.next()));
        return true;
    }

    public static boolean A0C(C9237Zs c9237Zs, Intent intent) throws C8310Ko {
        A07.get();
        return A0G(c9237Zs, intent, null);
    }

    public static boolean A0D(C9237Zs c9237Zs, Intent intent) throws C8310Ko {
        A07.get();
        if (0 != 0) {
            Activity activityA0D = c9237Zs.A0D();
            if (A01[7].length() == 30) {
                throw new RuntimeException();
            }
            A01[7] = "PLLjYBDqb811z0Dn6rlZ87lQdZ7C";
            if (activityA0D != null) {
                c9237Zs.A0B();
                try {
                    c9237Zs.A0D();
                    throw new NullPointerException(A06(InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED, 22, 63));
                } catch (ActivityNotFoundException e3) {
                    throw new C8310Ko(e3);
                } catch (Exception e4) {
                    c9237Zs.A07().AA0(A06(90, 8, 57), AbstractC75628E.A07, new C75638F(e4));
                    return false;
                }
            }
        }
        return false;
    }

    public static boolean A0E(C9237Zs c9237Zs, Intent intent) throws C8310Ko {
        return A0F(c9237Zs, A00(intent), -1);
    }

    public static boolean A0F(C9237Zs c9237Zs, Intent intent, int i3) throws C8310Ko {
        try {
            Activity currentActivity = ActivityUtils.A00();
            if (currentActivity == null) {
                currentActivity = c9237Zs.A0D();
            }
            if (currentActivity != null) {
                if (i3 >= 0) {
                    currentActivity.startActivityForResult(intent, i3);
                    return true;
                }
                currentActivity.startActivity(intent);
                return true;
            }
            return false;
        } catch (ActivityNotFoundException e3) {
            throw new C8310Ko(e3);
        }
    }

    public static boolean A0G(C9237Zs c9237Zs, Intent intent, InterfaceC8319Kz interfaceC8319Kz) throws C8310Ko {
        if (A0B(intent, C8187Im.A0X(c9237Zs))) {
            return false;
        }
        Context context = c9237Zs;
        if (A01[1].charAt(5) != 'g') {
            A01[2] = "mGLT8eS8inmCxtBfGXr0XCfYNSNKmj30";
            Context startContext = c9237Zs.A0D();
            if (startContext != null) {
                context = startContext;
            } else {
                intent.addFlags(DriveFile.MODE_READ_ONLY);
            }
            if (interfaceC8319Kz != null && !A0B(intent, C8187Im.A0Z(c9237Zs))) {
                c9237Zs.A0B();
                try {
                    throw new NullPointerException(A06(190, 13, 51));
                } catch (ActivityNotFoundException e3) {
                    throw new C8310Ko(e3);
                } catch (Exception e4) {
                    c9237Zs.A07().AA0(A06(90, 8, 57), AbstractC75628E.A08, new C75638F(e4));
                    return false;
                }
            }
            try {
                context.startActivity(intent);
                return true;
            } catch (ActivityNotFoundException e5) {
                throw new C8310Ko(e5);
            }
        }
        throw new RuntimeException();
    }

    public static boolean A0H(C9237Zs c9237Zs, Uri uri, String str) throws ActivityNotFoundException {
        A08.get();
        return A0I(c9237Zs, uri, str, null);
    }

    public static boolean A0I(C9237Zs c9237Zs, Uri uri, String str, InterfaceC8321L1 interfaceC8321L1) throws ActivityNotFoundException {
        if (interfaceC8321L1 == null || c9237Zs.A0D() == null) {
            return false;
        }
        new Bundle().putString(A06(98, 15, 52), str);
        uri.toString();
        c9237Zs.A0D();
        throw new NullPointerException(A06(172, 18, 74));
    }

    public static boolean A0J(C9237Zs c9237Zs, AdActivityIntent adActivityIntent) throws C8310Ko {
        return A0F(c9237Zs, A00(adActivityIntent), 0);
    }
}
