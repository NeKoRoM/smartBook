package com.arkivanov.essenty.statekeeper;

import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00018\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u000f\u001a\u00020\b*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroid/os/Bundle;", "", C14170v8.h.f104159W, "value", "Lkotlinx/serialization/SerializationStrategy;", "strategy", "", "c", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)V", "Lkotlinx/serialization/DeserializationStrategy;", "a", "(Landroid/os/Bundle;Ljava/lang/String;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/os/Bundle;Ljava/lang/String;Lcom/arkivanov/essenty/statekeeper/SerializableContainer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/os/Bundle;Ljava/lang/String;)Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "state-keeper_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BundleExtKt {
    /* JADX INFO: renamed from: a */
    public static final Object m55146a(Bundle bundle, String str, DeserializationStrategy strategy) {
        Intrinsics.m151744j(bundle, "<this>");
        Intrinsics.m151744j(strategy, "strategy");
        ClassLoader classLoader = bundle.getClassLoader();
        try {
            bundle.setClassLoader(ValueHolder.class.getClassLoader());
            ValueHolder valueHolder = (ValueHolder) bundle.getParcelable(str);
            bundle.setClassLoader(classLoader);
            if (valueHolder == null) {
                return null;
            }
            Object value = valueHolder.getValue();
            if (value != null) {
                return value;
            }
            byte[] bArr = (byte[]) valueHolder.getBytes().getValue();
            if (bArr != null) {
                return Utils_javaKt.m55191a(bArr, strategy);
            }
            return null;
        } catch (Throwable th) {
            bundle.setClassLoader(classLoader);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final SerializableContainer m55147b(Bundle bundle, String str) {
        Intrinsics.m151744j(bundle, "<this>");
        return (SerializableContainer) m55146a(bundle, str, SerializableContainer.INSTANCE.serializer());
    }

    /* JADX INFO: renamed from: c */
    public static final void m55148c(Bundle bundle, String str, final Object obj, final SerializationStrategy strategy) {
        Intrinsics.m151744j(bundle, "<this>");
        Intrinsics.m151744j(strategy, "strategy");
        bundle.putParcelable(str, new ValueHolder(obj, LazyKt.m150666b(new Function0<byte[]>() { // from class: com.arkivanov.essenty.statekeeper.BundleExtKt$putSerializable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final byte[] invoke() {
                Object obj2 = obj;
                if (obj2 != null) {
                    return Utils_javaKt.m55192b(obj2, strategy);
                }
                return null;
            }
        })));
    }

    /* JADX INFO: renamed from: d */
    public static final void m55149d(Bundle bundle, String str, SerializableContainer serializableContainer) {
        Intrinsics.m151744j(bundle, "<this>");
        m55148c(bundle, str, serializableContainer, SerializableContainer.INSTANCE.serializer());
    }
}
