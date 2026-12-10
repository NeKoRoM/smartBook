package androidx.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new Parcelable.Creator<DownloadRequest>() { // from class: androidx.media3.exoplayer.offline.DownloadRequest.1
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
    public final String f42375b;

    /* JADX INFO: renamed from: c */
    public final Uri f42376c;

    /* JADX INFO: renamed from: d */
    public final String f42377d;

    /* JADX INFO: renamed from: f */
    public final List f42378f;

    /* JADX INFO: renamed from: g */
    public final byte[] f42379g;

    /* JADX INFO: renamed from: h */
    public final String f42380h;

    /* JADX INFO: renamed from: i */
    public final byte[] f42381i;

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final String f42382a;

        /* JADX INFO: renamed from: b */
        private final Uri f42383b;

        /* JADX INFO: renamed from: c */
        private String f42384c;

        /* JADX INFO: renamed from: d */
        private List f42385d;

        /* JADX INFO: renamed from: e */
        private byte[] f42386e;

        /* JADX INFO: renamed from: f */
        private String f42387f;

        /* JADX INFO: renamed from: g */
        private byte[] f42388g;

        public Builder(String str, Uri uri) {
            this.f42382a = str;
            this.f42383b = uri;
        }

        /* JADX INFO: renamed from: a */
        public DownloadRequest m35739a() {
            String str = this.f42382a;
            Uri uri = this.f42383b;
            String str2 = this.f42384c;
            List listM80208z = this.f42385d;
            if (listM80208z == null) {
                listM80208z = ImmutableList.m80208z();
            }
            return new DownloadRequest(str, uri, str2, listM80208z, this.f42386e, this.f42387f, this.f42388g);
        }

        /* JADX INFO: renamed from: b */
        public Builder m35740b(String str) {
            this.f42387f = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m35741c(byte[] bArr) {
            this.f42388g = bArr;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m35742d(byte[] bArr) {
            this.f42386e = bArr;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m35743e(String str) {
            this.f42384c = str;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m35744f(List list) {
            this.f42385d = list;
            return this;
        }
    }

    public static class UnsupportedRequestException extends IOException {
    }

    DownloadRequest(Parcel parcel) {
        this.f42375b = (String) Util.m32999i(parcel.readString());
        this.f42376c = Uri.parse((String) Util.m32999i(parcel.readString()));
        this.f42377d = parcel.readString();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f42378f = Collections.unmodifiableList(arrayList);
        this.f42379g = parcel.createByteArray();
        this.f42380h = parcel.readString();
        this.f42381i = (byte[]) Util.m32999i(parcel.createByteArray());
    }

    private DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2) {
        int iM33025r0 = Util.m33025r0(uri, str2);
        if (iM33025r0 == 0 || iM33025r0 == 2 || iM33025r0 == 1) {
            Assertions.m32641b(str3 == null, "customCacheKey must be null for type: " + iM33025r0);
        }
        this.f42375b = str;
        this.f42376c = uri;
        this.f42377d = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f42378f = Collections.unmodifiableList(arrayList);
        this.f42379g = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f42380h = str3;
        this.f42381i = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : Util.f39948f;
    }

    /* JADX INFO: renamed from: a */
    public DownloadRequest m35736a(DownloadRequest downloadRequest) {
        List listEmptyList;
        Assertions.m32640a(this.f42375b.equals(downloadRequest.f42375b));
        if (this.f42378f.isEmpty() || downloadRequest.f42378f.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            listEmptyList = new ArrayList(this.f42378f);
            for (int i3 = 0; i3 < downloadRequest.f42378f.size(); i3++) {
                StreamKey streamKey = (StreamKey) downloadRequest.f42378f.get(i3);
                if (!listEmptyList.contains(streamKey)) {
                    listEmptyList.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.f42375b, downloadRequest.f42376c, downloadRequest.f42377d, listEmptyList, downloadRequest.f42379g, downloadRequest.f42380h, downloadRequest.f42381i);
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
        return this.f42375b.equals(downloadRequest.f42375b) && this.f42376c.equals(downloadRequest.f42376c) && Util.m32981c(this.f42377d, downloadRequest.f42377d) && this.f42378f.equals(downloadRequest.f42378f) && Arrays.equals(this.f42379g, downloadRequest.f42379g) && Util.m32981c(this.f42380h, downloadRequest.f42380h) && Arrays.equals(this.f42381i, downloadRequest.f42381i);
    }

    public final int hashCode() {
        int iHashCode = ((this.f42375b.hashCode() * 961) + this.f42376c.hashCode()) * 31;
        String str = this.f42377d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f42378f.hashCode()) * 31) + Arrays.hashCode(this.f42379g)) * 31;
        String str2 = this.f42380h;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f42381i);
    }

    public String toString() {
        return this.f42377d + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f42375b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f42375b);
        parcel.writeString(this.f42376c.toString());
        parcel.writeString(this.f42377d);
        parcel.writeInt(this.f42378f.size());
        for (int i4 = 0; i4 < this.f42378f.size(); i4++) {
            parcel.writeParcelable((Parcelable) this.f42378f.get(i4), 0);
        }
        parcel.writeByteArray(this.f42379g);
        parcel.writeString(this.f42380h);
        parcel.writeByteArray(this.f42381i);
    }
}
