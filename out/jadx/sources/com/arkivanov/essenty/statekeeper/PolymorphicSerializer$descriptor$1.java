package com.arkivanov.essenty.statekeeper;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
final class PolymorphicSerializer$descriptor$1 extends Lambda implements Function1<ClassSerialDescriptorBuilder, Unit> {

    /* JADX INFO: renamed from: g */
    public static final PolymorphicSerializer$descriptor$1 f61828g = new PolymorphicSerializer$descriptor$1();

    PolymorphicSerializer$descriptor$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m55175b(ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
        Intrinsics.m151744j(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        buildClassSerialDescriptor.m159925a("type", StringSerializer.f182747a.getDescriptor(), CollectionsKt.m151042n(), false);
        ClassSerialDescriptorBuilder.m159924b(buildClassSerialDescriptor, "value", PolymorphicSerializer.ContextualSerialDescriptor.f61824a, null, false, 12, null);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m55175b((ClassSerialDescriptorBuilder) obj);
        return Unit.f175455a;
    }
}
