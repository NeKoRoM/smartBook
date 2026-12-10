package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.common.FileTypes;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.amr.AmrExtractor;
import androidx.media3.extractor.avi.AviExtractor;
import androidx.media3.extractor.bmp.BmpExtractor;
import androidx.media3.extractor.flac.FlacExtractor;
import androidx.media3.extractor.flv.FlvExtractor;
import androidx.media3.extractor.heif.HeifExtractor;
import androidx.media3.extractor.jpeg.JpegExtractor;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.ogg.OggExtractor;
import androidx.media3.extractor.p008ts.Ac3Extractor;
import androidx.media3.extractor.p008ts.Ac4Extractor;
import androidx.media3.extractor.p008ts.AdtsExtractor;
import androidx.media3.extractor.p008ts.DefaultTsPayloadReaderFactory;
import androidx.media3.extractor.p008ts.PsExtractor;
import androidx.media3.extractor.p008ts.TsExtractor;
import androidx.media3.extractor.png.PngExtractor;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractor;
import androidx.media3.extractor.wav.WavExtractor;
import androidx.media3.extractor.webp.WebpExtractor;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DefaultExtractorsFactory implements ExtractorsFactory {

    /* JADX INFO: renamed from: r */
    private static final int[] f44000r = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20};

    /* JADX INFO: renamed from: s */
    private static final ExtensionLoader f44001s = new ExtensionLoader(new ExtensionLoader.ConstructorSupplier() { // from class: androidx.media3.extractor.b
        @Override // androidx.media3.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
        /* JADX INFO: renamed from: a */
        public final Constructor mo37246a() {
            return DefaultExtractorsFactory.m37241e();
        }
    });

    /* JADX INFO: renamed from: t */
    private static final ExtensionLoader f44002t = new ExtensionLoader(new ExtensionLoader.ConstructorSupplier() { // from class: androidx.media3.extractor.c
        @Override // androidx.media3.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
        /* JADX INFO: renamed from: a */
        public final Constructor mo37246a() {
            return DefaultExtractorsFactory.m37242f();
        }
    });

    /* JADX INFO: renamed from: b */
    private boolean f44003b;

    /* JADX INFO: renamed from: c */
    private boolean f44004c;

    /* JADX INFO: renamed from: d */
    private int f44005d;

    /* JADX INFO: renamed from: e */
    private int f44006e;

    /* JADX INFO: renamed from: f */
    private int f44007f;

    /* JADX INFO: renamed from: g */
    private int f44008g;

    /* JADX INFO: renamed from: h */
    private int f44009h;

    /* JADX INFO: renamed from: i */
    private int f44010i;

    /* JADX INFO: renamed from: j */
    private int f44011j;

    /* JADX INFO: renamed from: l */
    private int f44013l;

    /* JADX INFO: renamed from: m */
    private ImmutableList f44014m;

    /* JADX INFO: renamed from: o */
    private boolean f44016o;

    /* JADX INFO: renamed from: q */
    private int f44018q;

    /* JADX INFO: renamed from: k */
    private int f44012k = 1;

    /* JADX INFO: renamed from: n */
    private int f44015n = 112800;

    /* JADX INFO: renamed from: p */
    private SubtitleParser.Factory f44017p = new DefaultSubtitleParserFactory();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    static final class ExtensionLoader {

        /* JADX INFO: renamed from: a */
        private final ConstructorSupplier f44019a;

        /* JADX INFO: renamed from: b */
        private final AtomicBoolean f44020b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c */
        private Constructor f44021c;

        public interface ConstructorSupplier {
            /* JADX INFO: renamed from: a */
            Constructor mo37246a();
        }

        public ExtensionLoader(ConstructorSupplier constructorSupplier) {
            this.f44019a = constructorSupplier;
        }

        /* JADX INFO: renamed from: b */
        private Constructor m37244b() {
            synchronized (this.f44020b) {
                if (this.f44020b.get()) {
                    return this.f44021c;
                }
                try {
                    return this.f44019a.mo37246a();
                } catch (ClassNotFoundException unused) {
                    this.f44020b.set(true);
                    return this.f44021c;
                } catch (Exception e3) {
                    throw new RuntimeException("Error instantiating extension", e3);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public Extractor m37245a(Object... objArr) {
            Constructor constructorM37244b = m37244b();
            if (constructorM37244b == null) {
                return null;
            }
            try {
                return (Extractor) constructorM37244b.newInstance(objArr);
            } catch (Exception e3) {
                throw new IllegalStateException("Unexpected error creating extractor", e3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m37240d(int i3, List list) {
        switch (i3) {
            case 0:
                list.add(new Ac3Extractor());
                break;
            case 1:
                list.add(new Ac4Extractor());
                break;
            case 2:
                list.add(new AdtsExtractor((this.f44004c ? 2 : 0) | ((this.f44005d | (this.f44003b ? 1 : 0)) == true ? 1 : 0)));
                break;
            case 3:
                list.add(new AmrExtractor((this.f44004c ? 2 : 0) | this.f44006e | (this.f44003b ? 1 : 0)));
                break;
            case 4:
                Extractor extractorM37245a = f44001s.m37245a(Integer.valueOf(this.f44007f));
                if (extractorM37245a == null) {
                    list.add(new FlacExtractor(this.f44007f));
                } else {
                    list.add(extractorM37245a);
                }
                break;
            case 5:
                list.add(new FlvExtractor());
                break;
            case 6:
                list.add(new MatroskaExtractor(this.f44008g));
                break;
            case 7:
                list.add(new Mp3Extractor((this.f44004c ? 2 : 0) | this.f44011j | (this.f44003b ? 1 : 0)));
                break;
            case 8:
                list.add(new FragmentedMp4Extractor(this.f44010i));
                list.add(new Mp4Extractor(this.f44009h));
                break;
            case 9:
                list.add(new OggExtractor());
                break;
            case 10:
                list.add(new PsExtractor());
                break;
            case 11:
                if (this.f44014m == null) {
                    this.f44014m = ImmutableList.m80208z();
                }
                list.add(new TsExtractor(this.f44012k, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(this.f44013l, this.f44014m), this.f44015n));
                break;
            case 12:
                list.add(new WavExtractor());
                break;
            case 14:
                list.add(new JpegExtractor(this.f44018q));
                break;
            case 15:
                Extractor extractorM37245a2 = f44002t.m37245a(new Object[0]);
                if (extractorM37245a2 != null) {
                    list.add(extractorM37245a2);
                }
                break;
            case 16:
                list.add(new AviExtractor());
                break;
            case 17:
                list.add(new PngExtractor());
                break;
            case 18:
                list.add(new WebpExtractor());
                break;
            case 19:
                list.add(new BmpExtractor());
                break;
            case 20:
                int i4 = this.f44009h;
                if ((i4 & 2) == 0 && (i4 & 4) == 0) {
                    list.add(new HeifExtractor());
                    break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static Constructor m37241e() {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(Extractor.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static Constructor m37242f() {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(Extractor.class).getConstructor(null);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: a */
    public synchronized Extractor[] mo36365a(Uri uri, Map map) {
        Extractor[] extractorArr;
        try {
            int[] iArr = f44000r;
            ArrayList arrayList = new ArrayList(iArr.length);
            int iM31828b = FileTypes.m31828b(map);
            if (iM31828b != -1) {
                m37240d(iM31828b, arrayList);
            }
            int iM31829c = FileTypes.m31829c(uri);
            if (iM31829c != -1 && iM31829c != iM31828b) {
                m37240d(iM31829c, arrayList);
            }
            for (int i3 : iArr) {
                if (i3 != iM31828b && i3 != iM31829c) {
                    m37240d(i3, arrayList);
                }
            }
            extractorArr = new Extractor[arrayList.size()];
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                extractorArr[i4] = this.f44016o ? new SubtitleTranscodingExtractor((Extractor) arrayList.get(i4), this.f44017p) : (Extractor) arrayList.get(i4);
            }
        } catch (Throwable th) {
            throw th;
        }
        return extractorArr;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public synchronized Extractor[] createExtractors() {
        return mo36365a(Uri.EMPTY, new HashMap());
    }

    /* JADX INFO: renamed from: g */
    public synchronized DefaultExtractorsFactory m37243g(int i3) {
        this.f44018q = i3;
        return this;
    }
}
