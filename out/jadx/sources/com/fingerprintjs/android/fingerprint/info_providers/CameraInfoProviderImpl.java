package com.fingerprintjs.android.fingerprint.info_providers;

import android.hardware.Camera;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import com.fingerprintjs.android.fingerprint.tools.ThreadingKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0007¨\u0006\u000e"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/CameraInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/CameraInfoProvider;", "<init>", "()V", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/CameraInfo;", "c", "()Ljava/util/List;", "", "type", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Ljava/lang/String;", "a", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CameraInfoProviderImpl implements CameraInfoProvider {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final List m66213c() {
        Object objM66475b = ThreadingKt.m66475b(1000L, new Function0<Integer>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CameraInfoProviderImpl$extractInfo$numberOfCameras$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(Camera.getNumberOfCameras());
            }
        });
        if (Result.m150690g(objM66475b)) {
            objM66475b = 0;
        }
        int iIntValue = ((Number) objM66475b).intValue();
        LinkedList linkedList = new LinkedList();
        for (int i3 = 0; i3 < iIntValue; i3++) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i3, cameraInfo);
            linkedList.add(new CameraInfo(String.valueOf(i3), m66214d(cameraInfo.facing), String.valueOf(cameraInfo.orientation)));
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: d */
    private final String m66214d(int type) {
        if (type != 0) {
            return type != 1 ? "" : "front";
        }
        return "back";
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.CameraInfoProvider
    /* JADX INFO: renamed from: a */
    public List mo66211a() {
        return (List) ExceptionSafeExecutorKt.m66378a(new Function0<List<? extends CameraInfo>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CameraInfoProviderImpl$getCameraInfo$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return this.f72157g.m66213c();
            }
        }, CollectionsKt.m151042n());
    }
}
