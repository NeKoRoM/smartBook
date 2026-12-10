package com.google.mlkit.p202nl.languageid.bundled.internal;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.p202nl.languageid.IdentifiedLanguage;
import com.google.mlkit.p202nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierDelegate;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThickLanguageIdentifier implements LanguageIdentifierDelegate {

    /* JADX INFO: renamed from: c */
    private static boolean f93472c;

    /* JADX INFO: renamed from: a */
    private final Context f93473a;

    /* JADX INFO: renamed from: b */
    private long f93474b;

    ThickLanguageIdentifier(Context context, LanguageIdentificationOptions languageIdentificationOptions) {
        this.f93473a = context;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m87857b() {
        if (f93472c) {
            return;
        }
        try {
            System.loadLibrary("language_id_l2c_jni");
            f93472c = true;
        } catch (UnsatisfiedLinkError e3) {
            throw new MlKitException("Couldn't load language identification library.", 13, e3);
        }
    }

    private native void nativeDestroy(long j3);

    private native IdentifiedLanguage[] nativeIdentifyPossibleLanguages(long j3, byte[] bArr, float f3);

    private native long nativeInitFromBuffer(MappedByteBuffer mappedByteBuffer, long j3);

    @Override // com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierDelegate
    /* JADX INFO: renamed from: a */
    public final List mo87858a(String str, float f3) {
        Preconditions.checkState(this.f93474b != 0);
        IdentifiedLanguage[] identifiedLanguageArrNativeIdentifyPossibleLanguages = nativeIdentifyPossibleLanguages(this.f93474b, str.getBytes(StandardCharsets.UTF_8), f3);
        ArrayList arrayList = new ArrayList();
        for (IdentifiedLanguage identifiedLanguage : identifiedLanguageArrNativeIdentifyPossibleLanguages) {
            arrayList.add(new IdentifiedLanguage(identifiedLanguage.m87851b(), identifiedLanguage.m87850a()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierDelegate
    public final void init() throws MlKitException {
        Preconditions.checkState(this.f93474b == 0);
        m87857b();
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = this.f93473a.getAssets().openFd("tflite_langid.tflite.jpg");
            try {
                FileChannel channel = new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor()).getChannel();
                try {
                    long jNativeInitFromBuffer = nativeInitFromBuffer(channel.map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength()), assetFileDescriptorOpenFd.getDeclaredLength());
                    this.f93474b = jNativeInitFromBuffer;
                    if (jNativeInitFromBuffer == 0) {
                        throw new MlKitException("Couldn't load language identification model", 13);
                    }
                    channel.close();
                    assetFileDescriptorOpenFd.close();
                    return;
                } catch (Throwable th) {
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
            if (assetFileDescriptorOpenFd != null) {
                assetFileDescriptorOpenFd.close();
            }
            throw th3;
        } catch (IOException e3) {
            throw new MlKitException("Couldn't open language identification model file", 13, e3);
        }
    }

    @Override // com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierDelegate
    public final void release() {
        long j3 = this.f93474b;
        if (j3 == 0) {
            return;
        }
        nativeDestroy(j3);
        this.f93474b = 0L;
    }
}
