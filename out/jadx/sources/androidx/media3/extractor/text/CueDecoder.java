package androidx.media3.extractor.text;

import android.os.Bundle;
import android.os.Parcel;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class CueDecoder {
    /* JADX INFO: renamed from: a */
    public CuesWithTiming m37888a(long j3, byte[] bArr, int i3, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i3, i4);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new CuesWithTiming(BundleableUtil.m32663d(Cue.f39780L, (ArrayList) Assertions.m32644e(bundle.getParcelableArrayList("c"))), j3, bundle.getLong(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
    }
}
