package androidx.media3.extractor.mp4;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.metadata.mp4.SlowMotionData;
import com.google.common.base.Splitter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
final class SefReader {

    /* JADX INFO: renamed from: d */
    private static final Splitter f44705d = Splitter.m79335f(':');

    /* JADX INFO: renamed from: e */
    private static final Splitter f44706e = Splitter.m79335f('*');

    /* JADX INFO: renamed from: a */
    private final List f44707a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private int f44708b = 0;

    /* JADX INFO: renamed from: c */
    private int f44709c;

    /* JADX INFO: loaded from: classes.dex */
    private static final class DataReference {

        /* JADX INFO: renamed from: a */
        public final int f44710a;

        /* JADX INFO: renamed from: b */
        public final long f44711b;

        /* JADX INFO: renamed from: c */
        public final int f44712c;

        public DataReference(int i3, long j3, int i4) {
            this.f44710a = i3;
            this.f44711b = j3;
            this.f44712c = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m37819a(ExtractorInput extractorInput, PositionHolder positionHolder) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        extractorInput.readFully(parsableByteArray.m32857e(), 0, 8);
        this.f44709c = parsableByteArray.m32871u() + 8;
        if (parsableByteArray.m32867q() != 1397048916) {
            positionHolder.f44084a = 0L;
        } else {
            positionHolder.f44084a = extractorInput.getPosition() - ((long) (this.f44709c - 12));
            this.f44708b = 2;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m37820b(String str) throws ParserException {
        str.hashCode();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw ParserException.m32133a("Invalid SEF name", null);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m37821d(ExtractorInput extractorInput, PositionHolder positionHolder) {
        long length = extractorInput.getLength();
        int i3 = this.f44709c - 20;
        ParsableByteArray parsableByteArray = new ParsableByteArray(i3);
        extractorInput.readFully(parsableByteArray.m32857e(), 0, i3);
        for (int i4 = 0; i4 < i3 / 12; i4++) {
            parsableByteArray.m32853V(2);
            short sM32873w = parsableByteArray.m32873w();
            if (sM32873w == 2192 || sM32873w == 2816 || sM32873w == 2817 || sM32873w == 2819 || sM32873w == 2820) {
                this.f44707a.add(new DataReference(sM32873w, (length - ((long) this.f44709c)) - ((long) parsableByteArray.m32871u()), parsableByteArray.m32871u()));
            } else {
                parsableByteArray.m32853V(8);
            }
        }
        if (this.f44707a.isEmpty()) {
            positionHolder.f44084a = 0L;
        } else {
            this.f44708b = 3;
            positionHolder.f44084a = ((DataReference) this.f44707a.get(0)).f44711b;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m37822e(ExtractorInput extractorInput, List list) throws ParserException {
        long position = extractorInput.getPosition();
        int length = (int) ((extractorInput.getLength() - extractorInput.getPosition()) - ((long) this.f44709c));
        ParsableByteArray parsableByteArray = new ParsableByteArray(length);
        extractorInput.readFully(parsableByteArray.m32857e(), 0, length);
        for (int i3 = 0; i3 < this.f44707a.size(); i3++) {
            DataReference dataReference = (DataReference) this.f44707a.get(i3);
            parsableByteArray.m32852U((int) (dataReference.f44711b - position));
            parsableByteArray.m32853V(4);
            int iM32871u = parsableByteArray.m32871u();
            int iM37820b = m37820b(parsableByteArray.m32836E(iM32871u));
            int i4 = dataReference.f44712c - (iM32871u + 8);
            if (iM37820b == 2192) {
                list.add(m37823f(parsableByteArray, i4));
            } else if (iM37820b != 2816 && iM37820b != 2817 && iM37820b != 2819 && iM37820b != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static SlowMotionData m37823f(ParsableByteArray parsableByteArray, int i3) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List listM79342k = f44706e.m79342k(parsableByteArray.m32836E(i3));
        for (int i4 = 0; i4 < listM79342k.size(); i4++) {
            List listM79342k2 = f44705d.m79342k((CharSequence) listM79342k.get(i4));
            if (listM79342k2.size() != 3) {
                throw ParserException.m32133a(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listM79342k2.get(0)), Long.parseLong((String) listM79342k2.get(1)), 1 << (Integer.parseInt((String) listM79342k2.get(2)) - 1)));
            } catch (NumberFormatException e3) {
                throw ParserException.m32133a(null, e3);
            }
        }
        return new SlowMotionData(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public int m37824c(ExtractorInput extractorInput, PositionHolder positionHolder, List list) throws ParserException {
        int i3 = this.f44708b;
        long j3 = 0;
        if (i3 == 0) {
            long length = extractorInput.getLength();
            if (length != -1 && length >= 8) {
                j3 = length - 8;
            }
            positionHolder.f44084a = j3;
            this.f44708b = 1;
        } else if (i3 == 1) {
            m37819a(extractorInput, positionHolder);
        } else if (i3 == 2) {
            m37821d(extractorInput, positionHolder);
        } else {
            if (i3 != 3) {
                throw new IllegalStateException();
            }
            m37822e(extractorInput, list);
            positionHolder.f44084a = 0L;
        }
        return 1;
    }

    /* JADX INFO: renamed from: g */
    public void m37825g() {
        this.f44707a.clear();
        this.f44708b = 0;
    }
}
