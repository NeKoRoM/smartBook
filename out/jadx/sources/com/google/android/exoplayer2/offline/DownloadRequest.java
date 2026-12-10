package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new Parcelable.Creator<DownloadRequest>() { // from class: com.google.android.exoplayer2.offline.DownloadRequest.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DownloadRequest[] newArray(int i3) {
            return new DownloadRequest[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final String f76765b;

    /* JADX INFO: renamed from: c */
    public final Uri f76766c;

    /* JADX INFO: renamed from: d */
    public final String f76767d;

    /* JADX INFO: renamed from: f */
    public final List f76768f;

    /* JADX INFO: renamed from: g */
    public final byte[] f76769g;

    /* JADX INFO: renamed from: h */
    public final String f76770h;

    /* JADX INFO: renamed from: i */
    public final byte[] f76771i;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final String f76772a;

        /* JADX INFO: renamed from: b */
        private final Uri f76773b;

        /* JADX INFO: renamed from: c */
        private String f76774c;

        /* JADX INFO: renamed from: d */
        private List f76775d;

        /* JADX INFO: renamed from: e */
        private byte[] f76776e;

        /* JADX INFO: renamed from: f */
        private String f76777f;

        /* JADX INFO: renamed from: g */
        private byte[] f76778g;

        public Builder(String str, Uri uri) {
            this.f76772a = str;
            this.f76773b = uri;
        }

        /* JADX INFO: renamed from: a */
        public DownloadRequest m70537a() {
            String str = this.f76772a;
            Uri uri = this.f76773b;
            String str2 = this.f76774c;
            List listM80208z = this.f76775d;
            if (listM80208z == null) {
                listM80208z = ImmutableList.m80208z();
            }
            return new DownloadRequest(str, uri, str2, listM80208z, this.f76776e, this.f76777f, this.f76778g);
        }

        /* JADX INFO: renamed from: b */
        public Builder m70538b(String str) {
            this.f76777f = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m70539c(byte[] bArr) {
            this.f76778g = bArr;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m70540d(byte[] bArr) {
            this.f76776e = bArr;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m70541e(String str) {
            this.f76774c = str;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m70542f(List list) {
            this.f76775d = list;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class UnsupportedRequestException extends IOException {
    }

    DownloadRequest(Parcel parcel) {
        this.f76765b = (String) Util.m74036j(parcel.readString());
        this.f76766c = Uri.parse((String) Util.m74036j(parcel.readString()));
        this.f76767d = parcel.readString();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f76768f = Collections.unmodifiableList(arrayList);
        this.f76769g = parcel.createByteArray();
        this.f76770h = parcel.readString();
        this.f76771i = (byte[]) Util.m74036j(parcel.createByteArray());
    }

    private DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2) {
        int iM74047o0 = Util.m74047o0(uri, str2);
        if (iM74047o0 == 0 || iM74047o0 == 2 || iM74047o0 == 1) {
            Assertions.m73583b(str3 == null, "customCacheKey must be null for type: " + iM74047o0);
        }
        this.f76765b = str;
        this.f76766c = uri;
        this.f76767d = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f76768f = Collections.unmodifiableList(arrayList);
        this.f76769g = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f76770h = str3;
        this.f76771i = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : Util.f80622f;
    }

    /* JADX INFO: renamed from: a */
    public DownloadRequest m70534a(DownloadRequest downloadRequest) {
        List listEmptyList;
        Assertions.m73582a(this.f76765b.equals(downloadRequest.f76765b));
        if (this.f76768f.isEmpty() || downloadRequest.f76768f.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            listEmptyList = new ArrayList(this.f76768f);
            for (int i3 = 0; i3 < downloadRequest.f76768f.size(); i3++) {
                StreamKey streamKey = (StreamKey) downloadRequest.f76768f.get(i3);
                if (!listEmptyList.contains(streamKey)) {
                    listEmptyList.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.f76765b, downloadRequest.f76766c, downloadRequest.f76767d, listEmptyList, downloadRequest.f76769g, downloadRequest.f76770h, downloadRequest.f76771i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f76765b.equals(downloadRequest.f76765b) && this.f76766c.equals(downloadRequest.f76766c) && Util.m74015c(this.f76767d, downloadRequest.f76767d) && this.f76768f.equals(downloadRequest.f76768f) && Arrays.equals(this.f76769g, downloadRequest.f76769g) && Util.m74015c(this.f76770h, downloadRequest.f76770h) && Arrays.equals(this.f76771i, downloadRequest.f76771i);
    }

    public final int hashCode() {
        int iHashCode = ((this.f76765b.hashCode() * 961) + this.f76766c.hashCode()) * 31;
        String str = this.f76767d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f76768f.hashCode()) * 31) + Arrays.hashCode(this.f76769g)) * 31;
        String str2 = this.f76770h;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f76771i);
    }

    public String toString() {
        return this.f76767d + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f76765b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76765b);
        parcel.writeString(this.f76766c.toString());
        parcel.writeString(this.f76767d);
        parcel.writeInt(this.f76768f.size());
        for (int i4 = 0; i4 < this.f76768f.size(); i4++) {
            parcel.writeParcelable((Parcelable) this.f76768f.get(i4), 0);
        }
        parcel.writeByteArray(this.f76769g);
        parcel.writeString(this.f76770h);
        parcel.writeByteArray(this.f76771i);
    }
}
