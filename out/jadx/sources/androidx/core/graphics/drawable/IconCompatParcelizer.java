package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f35541a = versionedParcel.m41247p(iconCompat.f35541a, 1);
        iconCompat.f35543c = versionedParcel.m41241j(iconCompat.f35543c, 2);
        iconCompat.f35544d = versionedParcel.m41249r(iconCompat.f35544d, 3);
        iconCompat.f35545e = versionedParcel.m41247p(iconCompat.f35545e, 4);
        iconCompat.f35546f = versionedParcel.m41247p(iconCompat.f35546f, 5);
        iconCompat.f35547g = (ColorStateList) versionedParcel.m41249r(iconCompat.f35547g, 6);
        iconCompat.f35549i = versionedParcel.m41251t(iconCompat.f35549i, 7);
        iconCompat.f35550j = versionedParcel.m41251t(iconCompat.f35550j, 8);
        iconCompat.m27234v();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo41255x(true, true);
        iconCompat.m27235w(versionedParcel.mo41237f());
        int i3 = iconCompat.f35541a;
        if (-1 != i3) {
            versionedParcel.m41227F(i3, 1);
        }
        byte[] bArr = iconCompat.f35543c;
        if (bArr != null) {
            versionedParcel.m41223B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f35544d;
        if (parcelable != null) {
            versionedParcel.m41229H(parcelable, 3);
        }
        int i4 = iconCompat.f35545e;
        if (i4 != 0) {
            versionedParcel.m41227F(i4, 4);
        }
        int i5 = iconCompat.f35546f;
        if (i5 != 0) {
            versionedParcel.m41227F(i5, 5);
        }
        ColorStateList colorStateList = iconCompat.f35547g;
        if (colorStateList != null) {
            versionedParcel.m41229H(colorStateList, 6);
        }
        String str = iconCompat.f35549i;
        if (str != null) {
            versionedParcel.m41231J(str, 7);
        }
        String str2 = iconCompat.f35550j;
        if (str2 != null) {
            versionedParcel.m41231J(str2, 8);
        }
    }
}
