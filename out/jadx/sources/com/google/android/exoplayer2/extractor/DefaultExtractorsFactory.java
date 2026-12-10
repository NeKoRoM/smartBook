package com.google.android.exoplayer2.extractor;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.avi.AviExtractor;
import com.google.android.exoplayer2.extractor.flac.FlacExtractor;
import com.google.android.exoplayer2.extractor.flv.FlvExtractor;
import com.google.android.exoplayer2.extractor.jpeg.JpegExtractor;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.extractor.ogg.OggExtractor;
import com.google.android.exoplayer2.extractor.p197ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.p197ts.Ac4Extractor;
import com.google.android.exoplayer2.extractor.p197ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.p197ts.DefaultTsPayloadReaderFactory;
import com.google.android.exoplayer2.extractor.p197ts.PsExtractor;
import com.google.android.exoplayer2.extractor.p197ts.TsExtractor;
import com.google.android.exoplayer2.extractor.wav.WavExtractor;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class DefaultExtractorsFactory implements ExtractorsFactory {

    /* JADX INFO: renamed from: o */
    private static final int[] f75266o = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14};

    /* JADX INFO: renamed from: p */
    private static final ExtensionLoader f75267p = new ExtensionLoader(new ExtensionLoader.ConstructorSupplier() { // from class: com.google.android.exoplayer2.extractor.b
        @Override // com.google.android.exoplayer2.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
        /* JADX INFO: renamed from: a */
        public final Constructor mo69327a() {
            return DefaultExtractorsFactory.m69322e();
        }
    });

    /* JADX INFO: renamed from: q */
    private static final ExtensionLoader f75268q = new ExtensionLoader(new ExtensionLoader.ConstructorSupplier() { // from class: com.google.android.exoplayer2.extractor.c
        @Override // com.google.android.exoplayer2.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
        /* JADX INFO: renamed from: a */
        public final Constructor mo69327a() {
            return DefaultExtractorsFactory.m69323f();
        }
    });

    /* JADX INFO: renamed from: b */
    private boolean f75269b;

    /* JADX INFO: renamed from: c */
    private boolean f75270c;

    /* JADX INFO: renamed from: d */
    private int f75271d;

    /* JADX INFO: renamed from: e */
    private int f75272e;

    /* JADX INFO: renamed from: f */
    private int f75273f;

    /* JADX INFO: renamed from: g */
    private int f75274g;

    /* JADX INFO: renamed from: h */
    private int f75275h;

    /* JADX INFO: renamed from: i */
    private int f75276i;

    /* JADX INFO: renamed from: j */
    private int f75277j;

    /* JADX INFO: renamed from: k */
    private int f75278k;

    /* JADX INFO: renamed from: l */
    private int f75279l;

    /* JADX INFO: renamed from: m */
    private ImmutableList f75280m;

    /* JADX INFO: renamed from: n */
    private int f75281n;

    /* JADX INFO: Access modifiers changed from: private */
    static final class ExtensionLoader {

        /* JADX INFO: renamed from: a */
        private final ConstructorSupplier f75282a;

        /* JADX INFO: renamed from: b */
        private final AtomicBoolean f75283b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c */
        private Constructor f75284c;

        /* JADX INFO: loaded from: classes5.dex */
        public interface ConstructorSupplier {
            /* JADX INFO: renamed from: a */
            Constructor mo69327a();
        }

        public ExtensionLoader(ConstructorSupplier constructorSupplier) {
            this.f75282a = constructorSupplier;
        }

        /* JADX INFO: renamed from: b */
        private Constructor m69325b() {
            synchronized (this.f75283b) {
                if (this.f75283b.get()) {
                    return this.f75284c;
                }
                try {
                    return this.f75282a.mo69327a();
                } catch (ClassNotFoundException unused) {
                    this.f75283b.set(true);
                    return this.f75284c;
                } catch (Exception e3) {
                    throw new RuntimeException("Error instantiating extension", e3);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public Extractor m69326a(Object... objArr) {
            Constructor constructorM69325b = m69325b();
            if (constructorM69325b == null) {
                return null;
            }
            try {
                return (Extractor) constructorM69325b.newInstance(objArr);
            } catch (Exception e3) {
                throw new IllegalStateException("Unexpected error creating extractor", e3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m69321d(int i3, List list) {
        switch (i3) {
            case 0:
                list.add(new Ac3Extractor());
                break;
            case 1:
                list.add(new Ac4Extractor());
                break;
            case 2:
                list.add(new AdtsExtractor((this.f75270c ? 2 : 0) | ((this.f75271d | (this.f75269b ? 1 : 0)) == true ? 1 : 0)));
                break;
            case 3:
                list.add(new AmrExtractor((this.f75270c ? 2 : 0) | this.f75272e | (this.f75269b ? 1 : 0)));
                break;
            case 4:
                Extractor extractorM69326a = f75267p.m69326a(Integer.valueOf(this.f75273f));
                if (extractorM69326a == null) {
                    list.add(new FlacExtractor(this.f75273f));
                } else {
                    list.add(extractorM69326a);
                }
                break;
            case 5:
                list.add(new FlvExtractor());
                break;
            case 6:
                list.add(new MatroskaExtractor(this.f75274g));
                break;
            case 7:
                list.add(new Mp3Extractor((this.f75270c ? 2 : 0) | this.f75277j | (this.f75269b ? 1 : 0)));
                break;
            case 8:
                list.add(new FragmentedMp4Extractor(this.f75276i));
                list.add(new Mp4Extractor(this.f75275h));
                break;
            case 9:
                list.add(new OggExtractor());
                break;
            case 10:
                list.add(new PsExtractor());
                break;
            case 11:
                if (this.f75280m == null) {
                    this.f75280m = ImmutableList.m80208z();
                }
                list.add(new TsExtractor(this.f75278k, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(this.f75279l, this.f75280m), this.f75281n));
                break;
            case 12:
                list.add(new WavExtractor());
                break;
            case 14:
                list.add(new JpegExtractor());
                break;
            case 15:
                Extractor extractorM69326a2 = f75268q.m69326a(new Object[0]);
                if (extractorM69326a2 != null) {
                    list.add(extractorM69326a2);
                }
                break;
            case 16:
                list.add(new AviExtractor());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static Constructor m69322e() {
        if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(Extractor.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static Constructor m69323f() {
        return Class.forName("com.google.android.exoplayer2.decoder.midi.MidiExtractor").asSubclass(Extractor.class).getConstructor(null);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: a */
    public synchronized Extractor[] mo69324a(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            int[] iArr = f75266o;
            arrayList = new ArrayList(iArr.length);
            int iM73675b = FileTypes.m73675b(map);
            if (iM73675b != -1) {
                m69321d(iM73675b, arrayList);
            }
            int iM73676c = FileTypes.m73676c(uri);
            if (iM73676c != -1 && iM73676c != iM73675b) {
                m69321d(iM73676c, arrayList);
            }
            for (int i3 : iArr) {
                if (i3 != iM73675b && i3 != iM73676c) {
                    m69321d(i3, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Extractor[]) arrayList.toArray(new Extractor[arrayList.size()]);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public synchronized Extractor[] createExtractors() {
        return mo69324a(Uri.EMPTY, new HashMap());
    }
}
