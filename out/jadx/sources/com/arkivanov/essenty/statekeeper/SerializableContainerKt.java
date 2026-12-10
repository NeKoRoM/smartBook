package com.arkivanov.essenty.statekeeper;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "Lkotlinx/serialization/SerializationStrategy;", "strategy", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "a", "(Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "Lkotlinx/serialization/DeserializationStrategy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/statekeeper/SerializableContainer;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "state-keeper_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class SerializableContainerKt {
    /* JADX INFO: renamed from: a */
    public static final SerializableContainer m55185a(Object obj, SerializationStrategy strategy) {
        Intrinsics.m151744j(strategy, "strategy");
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.m55179d(obj, strategy);
        return serializableContainer;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m55186b(SerializableContainer serializableContainer, DeserializationStrategy strategy) {
        Intrinsics.m151744j(serializableContainer, "<this>");
        Intrinsics.m151744j(strategy, "strategy");
        Object objM55178c = serializableContainer.m55178c(strategy);
        if (objM55178c != null) {
            return objM55178c;
        }
        throw new IllegalStateException("Required value was null.");
    }
}
