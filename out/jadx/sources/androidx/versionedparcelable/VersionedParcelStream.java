package androidx.versionedparcelable;

import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
class VersionedParcelStream extends VersionedParcel {

    /* JADX INFO: renamed from: m */
    private static final Charset f48060m = Charset.forName(C16907C.UTF16_NAME);

    /* JADX INFO: renamed from: d */
    private final DataInputStream f48061d;

    /* JADX INFO: renamed from: e */
    private final DataOutputStream f48062e;

    /* JADX INFO: renamed from: f */
    private DataInputStream f48063f;

    /* JADX INFO: renamed from: g */
    private DataOutputStream f48064g;

    /* JADX INFO: renamed from: h */
    private FieldBuffer f48065h;

    /* JADX INFO: renamed from: i */
    private boolean f48066i;

    /* JADX INFO: renamed from: j */
    int f48067j;

    /* JADX INFO: renamed from: k */
    private int f48068k;

    /* JADX INFO: renamed from: l */
    int f48069l;

    private static class FieldBuffer {

        /* JADX INFO: renamed from: a */
        final ByteArrayOutputStream f48071a;

        /* JADX INFO: renamed from: b */
        final DataOutputStream f48072b;

        /* JADX INFO: renamed from: c */
        private final int f48073c;

        /* JADX INFO: renamed from: d */
        private final DataOutputStream f48074d;

        FieldBuffer(int i3, DataOutputStream dataOutputStream) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.f48071a = byteArrayOutputStream;
            this.f48072b = new DataOutputStream(byteArrayOutputStream);
            this.f48073c = i3;
            this.f48074d = dataOutputStream;
        }

        /* JADX INFO: renamed from: a */
        void m41258a() throws IOException {
            this.f48072b.flush();
            int size = this.f48071a.size();
            this.f48074d.writeInt((this.f48073c << 16) | (size >= 65535 ? Settings.DEFAULT_INITIAL_WINDOW_SIZE : size));
            if (size >= 65535) {
                this.f48074d.writeInt(size);
            }
            this.f48071a.writeTo(this.f48074d);
        }
    }

    private VersionedParcelStream(InputStream inputStream, OutputStream outputStream, ArrayMap arrayMap, ArrayMap arrayMap2, ArrayMap arrayMap3) {
        super(arrayMap, arrayMap2, arrayMap3);
        this.f48067j = 0;
        this.f48068k = -1;
        this.f48069l = -1;
        DataInputStream dataInputStream = inputStream != null ? new DataInputStream(new FilterInputStream(inputStream) { // from class: androidx.versionedparcelable.VersionedParcelStream.1
            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i3 = versionedParcelStream.f48069l;
                if (i3 != -1 && versionedParcelStream.f48067j >= i3) {
                    throw new IOException();
                }
                int i4 = super.read();
                VersionedParcelStream.this.f48067j++;
                return i4;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i3, int i4) throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i5 = versionedParcelStream.f48069l;
                if (i5 != -1 && versionedParcelStream.f48067j >= i5) {
                    throw new IOException();
                }
                int i6 = super.read(bArr, i3, i4);
                if (i6 > 0) {
                    VersionedParcelStream.this.f48067j += i6;
                }
                return i6;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j3) throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i3 = versionedParcelStream.f48069l;
                if (i3 != -1 && versionedParcelStream.f48067j >= i3) {
                    throw new IOException();
                }
                long jSkip = super.skip(j3);
                if (jSkip > 0) {
                    VersionedParcelStream.this.f48067j += (int) jSkip;
                }
                return jSkip;
            }
        }) : null;
        this.f48061d = dataInputStream;
        DataOutputStream dataOutputStream = outputStream != null ? new DataOutputStream(outputStream) : null;
        this.f48062e = dataOutputStream;
        this.f48063f = dataInputStream;
        this.f48064g = dataOutputStream;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: A */
    public void mo41222A(byte[] bArr) {
        try {
            if (bArr != null) {
                this.f48064g.writeInt(bArr.length);
                this.f48064g.write(bArr);
            } else {
                this.f48064g.writeInt(-1);
            }
        } catch (IOException e3) {
            throw new VersionedParcel.ParcelException(e3);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: C */
    protected void mo41224C(CharSequence charSequence) {
        if (!this.f48066i) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: E */
    public void mo41226E(int i3) {
        try {
            this.f48064g.writeInt(i3);
        } catch (IOException e3) {
            throw new VersionedParcel.ParcelException(e3);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: G */
    public void mo41228G(Parcelable parcelable) {
        if (!this.f48066i) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: I */
    public void mo41230I(String str) {
        try {
            if (str != null) {
                byte[] bytes = str.getBytes(f48060m);
                this.f48064g.writeInt(bytes.length);
                this.f48064g.write(bytes);
            } else {
                this.f48064g.writeInt(-1);
            }
        } catch (IOException e3) {
            throw new VersionedParcel.ParcelException(e3);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: a */
    public void mo41235a() {
        FieldBuffer fieldBuffer = this.f48065h;
        if (fieldBuffer != null) {
            try {
                if (fieldBuffer.f48071a.size() != 0) {
                    this.f48065h.m41258a();
                }
                this.f48065h = null;
            } catch (IOException e3) {
                throw new VersionedParcel.ParcelException(e3);
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: b */
    protected VersionedParcel mo41236b() {
        return new VersionedParcelStream(this.f48063f, this.f48064g, this.f48049a, this.f48050b, this.f48051c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: f */
    public boolean mo41237f() {
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: g */
    public boolean mo41238g() {
        try {
            return this.f48063f.readBoolean();
        } catch (IOException e3) {
            throw new VersionedParcel.ParcelException(e3);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: i */
    public byte[] mo41240i() {
        try {
            int i3 = this.f48063f.readInt();
            if (i3 <= 0) {
                return null;
            }
            byte[] bArr = new byte[i3];
            this.f48063f.readFully(bArr);
            return bArr;
        } catch (IOException e3) {
            throw new VersionedParcel.ParcelException(e3);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: k */
    protected CharSequence mo41242k() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: m */
    public boolean mo41244m(int i3) {
        while (true) {
            try {
                int i4 = this.f48068k;
                if (i4 == i3) {
                    return true;
                }
                if (String.valueOf(i4).compareTo(String.valueOf(i3)) > 0) {
                    return false;
                }
                int i5 = this.f48067j;
                int i6 = this.f48069l;
                if (i5 < i6) {
                    this.f48061d.skip(i6 - i5);
                }
                this.f48069l = -1;
                int i7 = this.f48061d.readInt();
                this.f48067j = 0;
                int i8 = i7 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
                if (i8 == 65535) {
                    i8 = this.f48061d.readInt();
                }
                this.f48068k = (i7 >> 16) & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
                this.f48069l = i8;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: o */
    public int mo41246o() {
        try {
            return this.f48063f.readInt();
        } catch (IOException e3) {
            throw new VersionedParcel.ParcelException(e3);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: q */
    public Parcelable mo41248q() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: s */
    public String mo41250s() {
        try {
            int i3 = this.f48063f.readInt();
            if (i3 <= 0) {
                return null;
            }
            byte[] bArr = new byte[i3];
            this.f48063f.readFully(bArr);
            return new String(bArr, f48060m);
        } catch (IOException e3) {
            throw new VersionedParcel.ParcelException(e3);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: w */
    public void mo41254w(int i3) {
        mo41235a();
        FieldBuffer fieldBuffer = new FieldBuffer(i3, this.f48062e);
        this.f48065h = fieldBuffer;
        this.f48064g = fieldBuffer.f48072b;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: x */
    public void mo41255x(boolean z2, boolean z3) {
        if (!z2) {
            throw new RuntimeException("Serialization of this object is not allowed");
        }
        this.f48066i = z3;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: y */
    public void mo41256y(boolean z2) {
        try {
            this.f48064g.writeBoolean(z2);
        } catch (IOException e3) {
            throw new VersionedParcel.ParcelException(e3);
        }
    }
}
