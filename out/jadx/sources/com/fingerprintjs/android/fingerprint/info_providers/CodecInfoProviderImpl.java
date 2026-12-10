package com.fingerprintjs.android.fingerprint.info_providers;

import android.media.MediaCodecList;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/CodecInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/CodecInfoProvider;", "Landroid/media/MediaCodecList;", "codecList", "<init>", "(Landroid/media/MediaCodecList;)V", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/MediaCodecInfo;", "c", "()Ljava/util/List;", "a", "Landroid/media/MediaCodecList;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CodecInfoProviderImpl implements CodecInfoProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MediaCodecList codecList;

    public CodecInfoProviderImpl(MediaCodecList codecList) {
        Intrinsics.m151744j(codecList, "codecList");
        this.codecList = codecList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final List m66218c() {
        android.media.MediaCodecInfo[] codecInfos = this.codecList.getCodecInfos();
        Intrinsics.m151743i(codecInfos, "codecList.codecInfos");
        ArrayList arrayList = new ArrayList(codecInfos.length);
        for (android.media.MediaCodecInfo mediaCodecInfo : codecInfos) {
            String name = mediaCodecInfo.getName();
            Intrinsics.m151743i(name, "it.name");
            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
            Intrinsics.m151743i(supportedTypes, "it.supportedTypes");
            arrayList.add(new MediaCodecInfo(name, ArraysKt.m151013y1(supportedTypes)));
        }
        return arrayList;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.CodecInfoProvider
    /* JADX INFO: renamed from: a */
    public List mo66216a() {
        return (List) ExceptionSafeExecutorKt.m66378a(new Function0<List<? extends MediaCodecInfo>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CodecInfoProviderImpl$codecsList$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return this.f72159g.m66218c();
            }
        }, CollectionsKt.m151042n());
    }
}
