package com.monetization.ads.exo.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.yf0;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new C17649a();

    /* JADX INFO: renamed from: b */
    public final String f127613b;

    /* JADX INFO: renamed from: c */
    public final Uri f127614c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final String f127615d;

    /* JADX INFO: renamed from: e */
    public final List<StreamKey> f127616e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final byte[] f127617f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final String f127618g;

    /* JADX INFO: renamed from: h */
    public final byte[] f127619h;

    /* JADX INFO: renamed from: com.monetization.ads.exo.offline.DownloadRequest$a */
    final class C17649a implements Parcelable.Creator<DownloadRequest> {
        C17649a() {
        }

        @Override // android.os.Parcelable.Creator
        public final DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final DownloadRequest[] newArray(int i3) {
            return new DownloadRequest[i3];
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.offline.DownloadRequest$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static class C17650b {

        /* JADX INFO: renamed from: a */
        private final String f127620a;

        /* JADX INFO: renamed from: b */
        private final Uri f127621b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private String f127622c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private List<StreamKey> f127623d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private byte[] f127624e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private String f127625f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private byte[] f127626g;

        public C17650b(Uri uri, String str) {
            this.f127620a = str;
            this.f127621b = uri;
        }

        /* JADX INFO: renamed from: a */
        public final C17650b m116278a(@Nullable String str) {
            this.f127625f = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C17650b m116279a(@Nullable ArrayList arrayList) {
            this.f127623d = arrayList;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C17650b m116280a(@Nullable byte[] bArr) {
            this.f127626g = bArr;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final DownloadRequest m116281a() {
            String str = this.f127620a;
            Uri uri = this.f127621b;
            String str2 = this.f127622c;
            List listM143224h = this.f127623d;
            if (listM143224h == null) {
                listM143224h = yf0.m143224h();
            }
            return new DownloadRequest(str, uri, str2, listM143224h, this.f127624e, this.f127625f, this.f127626g);
        }

        /* JADX INFO: renamed from: b */
        public final C17650b m116282b(@Nullable String str) {
            this.f127622c = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C17650b m116283b(@Nullable byte[] bArr) {
            this.f127624e = bArr;
            return this;
        }
    }

    DownloadRequest(Parcel parcel) {
        this.f127613b = (String) u12.m141291a(parcel.readString());
        this.f127614c = Uri.parse((String) u12.m141291a(parcel.readString()));
        this.f127615d = parcel.readString();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f127616e = Collections.unmodifiableList(arrayList);
        this.f127617f = parcel.createByteArray();
        this.f127618g = parcel.readString();
        this.f127619h = (byte[]) u12.m141291a(parcel.createByteArray());
    }

    private DownloadRequest(String str, Uri uri, @Nullable String str2, List<StreamKey> list, @Nullable byte[] bArr, @Nullable String str3, @Nullable byte[] bArr2) {
        int iM141280a = u12.m141280a(uri, str2);
        if (iM141280a == 0 || iM141280a == 2 || iM141280a == 1) {
            C21988le.m138530a("customCacheKey must be null for type: " + iM141280a, str3 == null);
        }
        this.f127613b = str;
        this.f127614c = uri;
        this.f127615d = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f127616e = Collections.unmodifiableList(arrayList);
        this.f127617f = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f127618g = str3;
        this.f127619h = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : u12.f159074f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX INFO: renamed from: a */
    public final DownloadRequest m116277a(DownloadRequest downloadRequest) {
        ?? EmptyList;
        if (!this.f127613b.equals(downloadRequest.f127613b)) {
            throw new IllegalArgumentException();
        }
        if (this.f127616e.isEmpty() || downloadRequest.f127616e.isEmpty()) {
            EmptyList = Collections.emptyList();
        } else {
            EmptyList = new ArrayList(this.f127616e);
            for (int i3 = 0; i3 < downloadRequest.f127616e.size(); i3++) {
                StreamKey streamKey = downloadRequest.f127616e.get(i3);
                if (!EmptyList.contains(streamKey)) {
                    EmptyList.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.f127613b, downloadRequest.f127614c, downloadRequest.f127615d, EmptyList, downloadRequest.f127617f, downloadRequest.f127618g, downloadRequest.f127619h);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f127613b.equals(downloadRequest.f127613b) && this.f127614c.equals(downloadRequest.f127614c) && u12.m141302a(this.f127615d, downloadRequest.f127615d) && this.f127616e.equals(downloadRequest.f127616e) && Arrays.equals(this.f127617f, downloadRequest.f127617f) && u12.m141302a(this.f127618g, downloadRequest.f127618g) && Arrays.equals(this.f127619h, downloadRequest.f127619h);
    }

    public final int hashCode() {
        int iHashCode = (this.f127614c.hashCode() + (this.f127613b.hashCode() * 961)) * 31;
        String str = this.f127615d;
        int iHashCode2 = (Arrays.hashCode(this.f127617f) + ((this.f127616e.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        String str2 = this.f127618g;
        return Arrays.hashCode(this.f127619h) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return this.f127615d + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f127613b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127613b);
        parcel.writeString(this.f127614c.toString());
        parcel.writeString(this.f127615d);
        parcel.writeInt(this.f127616e.size());
        for (int i4 = 0; i4 < this.f127616e.size(); i4++) {
            parcel.writeParcelable(this.f127616e.get(i4), 0);
        }
        parcel.writeByteArray(this.f127617f);
        parcel.writeString(this.f127618g);
        parcel.writeByteArray(this.f127619h);
    }
}
