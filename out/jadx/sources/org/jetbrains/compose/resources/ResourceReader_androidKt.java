package org.jetbrains.compose.resources;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.ByteStreamsKt;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u001e\u0010\u0006\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00000\u00038AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Lorg/jetbrains/compose/resources/ResourceReader;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lorg/jetbrains/compose/resources/ResourceReader;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "a", "(Landroidx/compose/runtime/ProvidableCompositionLocal;Landroidx/compose/runtime/Composer;I)Lorg/jetbrains/compose/resources/ResourceReader;", "currentOrPreview", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ResourceReader_androidKt {
    /* JADX INFO: renamed from: a */
    public static final ResourceReader m163690a(ProvidableCompositionLocal providableCompositionLocal, Composer composer, int i3) {
        Intrinsics.m151744j(providableCompositionLocal, "<this>");
        composer.mo14936q(-1260790148);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1260790148, i3, -1, "org.jetbrains.compose.resources.<get-currentOrPreview> (ResourceReader.android.kt:108)");
        }
        AndroidContextProviderKt.m163611a(composer, 0);
        ResourceReader resourceReader = (ResourceReader) composer.mo14900C(providableCompositionLocal);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return resourceReader;
    }

    /* JADX INFO: renamed from: b */
    public static final ResourceReader m163691b() {
        return new ResourceReader() { // from class: org.jetbrains.compose.resources.ResourceReader_androidKt$getPlatformResourceReader$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Lazy assets = LazyKt.m150666b(new Function0<AssetManager>() { // from class: org.jetbrains.compose.resources.ResourceReader_androidKt$getPlatformResourceReader$1$assets$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final AssetManager invoke() {
                    Context contextM163612b = AndroidContextProviderKt.m163612b();
                    if (contextM163612b != null) {
                        return contextM163612b.getAssets();
                    }
                    throw new IllegalStateException("Android context is not initialized. If it happens in the Preview mode then call PreviewContextConfigurationEffect() function.");
                }
            });

            /* JADX INFO: renamed from: c */
            private final AssetManager m163692c() {
                Object value = this.assets.getValue();
                Intrinsics.m151743i(value, "getValue(...)");
                return (AssetManager) value;
            }

            /* JADX INFO: renamed from: d */
            private final ClassLoader m163693d() {
                ClassLoader classLoader = ResourceReader_androidKt$getPlatformResourceReader$1.class.getClassLoader();
                if (classLoader != null) {
                    return classLoader;
                }
                throw new IllegalStateException("Cannot find class loader");
            }

            /* JADX INFO: renamed from: e */
            private final AssetManager m163694e() {
                try {
                    return AndroidContextProviderKt.m163613c().getAssets();
                } catch (NoClassDefFoundError unused) {
                    Log.d("ResourceReader", "Android Instrumentation context is not available.");
                    return null;
                }
            }

            /* JADX INFO: renamed from: f */
            private final InputStream m163695f(String path) throws MissingResourceException, IOException {
                try {
                    try {
                        InputStream inputStreamOpen = m163692c().open(path);
                        Intrinsics.m151741g(inputStreamOpen);
                        return inputStreamOpen;
                    } catch (FileNotFoundException unused) {
                        InputStream resourceAsStream = m163693d().getResourceAsStream(path);
                        if (resourceAsStream != null) {
                            return resourceAsStream;
                        }
                        throw new MissingResourceException(path);
                    }
                } catch (FileNotFoundException unused2) {
                    return m163696g(m163694e(), path);
                }
            }

            /* JADX INFO: renamed from: g */
            private final InputStream m163696g(AssetManager assetManager, String str) throws FileNotFoundException {
                InputStream inputStreamOpen = assetManager != null ? assetManager.open(str) : null;
                if (inputStreamOpen != null) {
                    return inputStreamOpen;
                }
                throw new FileNotFoundException("Current AssetManager is null.");
            }

            /* JADX INFO: renamed from: h */
            private final void m163697h(InputStream inputStream, byte[] bArr, int i3, int i4) throws IOException {
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = inputStream.read(bArr, i3 + i5, i4 - i5);
                    if (i6 <= 0) {
                        return;
                    } else {
                        i5 += i6;
                    }
                }
            }

            /* JADX INFO: renamed from: i */
            private final void m163698i(InputStream inputStream, long j3) throws IOException {
                long j4 = 0;
                while (j4 < j3) {
                    long jSkip = inputStream.skip(j3 - j4);
                    if (jSkip == 0) {
                        return;
                    } else {
                        j4 += jSkip;
                    }
                }
            }

            @Override // org.jetbrains.compose.resources.ResourceReader
            /* JADX INFO: renamed from: a */
            public Object mo163685a(String str, long j3, long j4, Continuation continuation) throws MissingResourceException, IOException {
                InputStream inputStreamM163695f = m163695f(str);
                int i3 = (int) j4;
                byte[] bArr = new byte[i3];
                try {
                    m163698i(inputStreamM163695f, j3);
                    m163697h(inputStreamM163695f, bArr, 0, i3);
                    Unit unit = Unit.f175455a;
                    CloseableKt.m151481a(inputStreamM163695f, null);
                    return bArr;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(inputStreamM163695f, th);
                        throw th2;
                    }
                }
            }

            @Override // org.jetbrains.compose.resources.ResourceReader
            /* JADX INFO: renamed from: b */
            public Object mo163686b(String str, Continuation continuation) throws MissingResourceException, IOException {
                InputStream inputStreamM163695f = m163695f(str);
                try {
                    byte[] bArrM151479c = ByteStreamsKt.m151479c(inputStreamM163695f);
                    CloseableKt.m151481a(inputStreamM163695f, null);
                    return bArrM151479c;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(inputStreamM163695f, th);
                        throw th2;
                    }
                }
            }
        };
    }
}
