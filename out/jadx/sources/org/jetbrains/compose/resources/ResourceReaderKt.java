package org.jetbrains.compose.resources;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\" \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\n"}, m150671d2 = {"Lorg/jetbrains/compose/resources/ResourceReader;", "a", "Lorg/jetbrains/compose/resources/ResourceReader;", "()Lorg/jetbrains/compose/resources/ResourceReader;", "DefaultResourceReader", "Landroidx/compose/runtime/ProvidableCompositionLocal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/ProvidableCompositionLocal;", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalResourceReader", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ResourceReaderKt {

    /* JADX INFO: renamed from: a */
    private static final ResourceReader f186144a = ResourceReader_androidKt.m163691b();

    /* JADX INFO: renamed from: b */
    private static final ProvidableCompositionLocal f186145b = CompositionLocalKt.m15174g(new Function0<ResourceReader>() { // from class: org.jetbrains.compose.resources.ResourceReaderKt$LocalResourceReader$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ResourceReader invoke() {
            return ResourceReaderKt.m163687a();
        }
    });

    /* JADX INFO: renamed from: a */
    public static final ResourceReader m163687a() {
        return f186144a;
    }

    /* JADX INFO: renamed from: b */
    public static final ProvidableCompositionLocal m163688b() {
        return f186145b;
    }
}
