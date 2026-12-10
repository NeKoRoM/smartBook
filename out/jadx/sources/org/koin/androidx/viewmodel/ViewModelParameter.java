package org.koin.androidx.viewmodel;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import org.koin.core.annotation.KoinInternalApi;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR%\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u00108\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\t\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lorg/koin/androidx/viewmodel/ViewModelParameter;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "a", "Lkotlin/reflect/KClass;", "()Lkotlin/reflect/KClass;", "clazz", "Lorg/koin/core/qualifier/Qualifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lorg/koin/core/qualifier/Qualifier;", "c", "()Lorg/koin/core/qualifier/Qualifier;", "qualifier", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersHolder;", "Lorg/koin/core/parameter/ParametersDefinition;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "parameters", "koin-android_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@KoinInternalApi
public final class ViewModelParameter<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final KClass clazz;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Qualifier qualifier;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function0 parameters;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final KClass getClazz() {
        return this.clazz;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Function0 getParameters() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Qualifier getQualifier() {
        return this.qualifier;
    }
}
