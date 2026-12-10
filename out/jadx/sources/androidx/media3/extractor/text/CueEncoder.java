package androidx.media3.extractor.text;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class CueEncoder {
    /* JADX INFO: renamed from: a */
    public byte[] m37889a(List list, long j3) {
        ArrayList<? extends Parcelable> arrayListM32668i = BundleableUtil.m32668i(list);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListM32668i);
        bundle.putLong(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, j3);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
