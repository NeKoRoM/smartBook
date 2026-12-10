package org.apache.commons.p422io.build;

import com.json.C14170v8;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import org.apache.commons.p422io.IOUtils;
import org.apache.commons.p422io.build.AbstractOrigin;
import org.apache.commons.p422io.input.ReaderInputStream;
import org.apache.commons.p422io.output.WriterOutputStream;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractOrigin<T, B extends AbstractOrigin<T, B>> extends AbstractSupplier<T, B> {

    /* JADX INFO: renamed from: a */
    final Object f184662a;

    /* JADX INFO: loaded from: classes13.dex */
    public static class ByteArrayOrigin extends AbstractOrigin<byte[], ByteArrayOrigin> {
        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: b */
        public byte[] mo162291b() {
            return (byte[]) get();
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: e */
        public InputStream mo162294e(OpenOption... openOptionArr) {
            return new ByteArrayInputStream((byte[]) this.f184662a);
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: h */
        public Reader mo162297h(Charset charset) {
            return new InputStreamReader(mo162294e(new OpenOption[0]), charset);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class CharSequenceOrigin extends AbstractOrigin<CharSequence, CharSequenceOrigin> {
        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: b */
        public byte[] mo162291b() {
            return ((CharSequence) this.f184662a).toString().getBytes(Charset.defaultCharset());
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: c */
        public CharSequence mo162292c(Charset charset) {
            return (CharSequence) get();
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: e */
        public InputStream mo162294e(OpenOption... openOptionArr) {
            return new ByteArrayInputStream(((CharSequence) this.f184662a).toString().getBytes(Charset.defaultCharset()));
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: h */
        public Reader mo162297h(Charset charset) {
            return new InputStreamReader(mo162294e(new OpenOption[0]), charset);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class FileOrigin extends AbstractOrigin<File, FileOrigin> {
        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: d */
        public File mo162293d() {
            return (File) get();
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: g */
        public Path mo162296g() {
            return ((File) get()).toPath();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class InputStreamOrigin extends AbstractOrigin<InputStream, InputStreamOrigin> {
        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: b */
        public byte[] mo162291b() {
            return IOUtils.m162247B((InputStream) this.f184662a);
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: e */
        public InputStream mo162294e(OpenOption... openOptionArr) {
            return (InputStream) get();
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: h */
        public Reader mo162297h(Charset charset) {
            return new InputStreamReader(mo162294e(new OpenOption[0]), charset);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class OutputStreamOrigin extends AbstractOrigin<OutputStream, OutputStreamOrigin> {
        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: f */
        public OutputStream mo162295f(OpenOption... openOptionArr) {
            return (OutputStream) get();
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: i */
        public Writer mo162298i(Charset charset, OpenOption... openOptionArr) {
            return new OutputStreamWriter((OutputStream) this.f184662a, charset);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class PathOrigin extends AbstractOrigin<Path, PathOrigin> {
        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: d */
        public File mo162293d() {
            return AbstractC26038b.m165422a(get()).toFile();
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: g */
        public Path mo162296g() {
            return AbstractC26038b.m165422a(get());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class ReaderOrigin extends AbstractOrigin<Reader, ReaderOrigin> {
        public ReaderOrigin(Reader reader) {
            super(reader);
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: b */
        public byte[] mo162291b() {
            return IOUtils.m162248C((Reader) this.f184662a, Charset.defaultCharset());
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: c */
        public CharSequence mo162292c(Charset charset) {
            return IOUtils.m162250E((Reader) this.f184662a);
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: e */
        public InputStream mo162294e(OpenOption... openOptionArr) {
            return ((ReaderInputStream.Builder) ReaderInputStream.m162704b().m162304g((Reader) this.f184662a)).m162710v(Charset.defaultCharset()).get();
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: h */
        public Reader mo162297h(Charset charset) {
            return (Reader) get();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class URIOrigin extends AbstractOrigin<URI, URIOrigin> {
        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: d */
        public File mo162293d() {
            return mo162296g().toFile();
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: g */
        public Path mo162296g() {
            return Paths.get((URI) get());
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class WriterOrigin extends AbstractOrigin<Writer, WriterOrigin> {
        public WriterOrigin(Writer writer) {
            super(writer);
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: f */
        public OutputStream mo162295f(OpenOption... openOptionArr) {
            return ((WriterOutputStream.Builder) WriterOutputStream.m162976a().m162305h((Writer) this.f184662a)).m162981v(Charset.defaultCharset()).get();
        }

        @Override // org.apache.commons.p422io.build.AbstractOrigin
        /* JADX INFO: renamed from: i */
        public Writer mo162298i(Charset charset, OpenOption... openOptionArr) {
            return (Writer) get();
        }
    }

    protected AbstractOrigin(Object obj) {
        Objects.requireNonNull(obj, "origin");
        this.f184662a = obj;
    }

    /* JADX INFO: renamed from: b */
    public byte[] mo162291b() {
        return Files.readAllBytes(mo162296g());
    }

    /* JADX INFO: renamed from: c */
    public CharSequence mo162292c(Charset charset) {
        return new String(mo162291b(), charset);
    }

    /* JADX INFO: renamed from: d */
    public File mo162293d() {
        throw new UnsupportedOperationException(String.format("%s#getFile() for %s origin %s", getClass().getSimpleName(), this.f184662a.getClass().getSimpleName(), this.f184662a));
    }

    /* JADX INFO: renamed from: e */
    public InputStream mo162294e(OpenOption... openOptionArr) {
        return Files.newInputStream(mo162296g(), openOptionArr);
    }

    /* JADX INFO: renamed from: f */
    public OutputStream mo162295f(OpenOption... openOptionArr) {
        return Files.newOutputStream(mo162296g(), openOptionArr);
    }

    /* JADX INFO: renamed from: g */
    public Path mo162296g() {
        throw new UnsupportedOperationException(String.format("%s#getPath() for %s origin %s", getClass().getSimpleName(), this.f184662a.getClass().getSimpleName(), this.f184662a));
    }

    @Override // org.apache.commons.p422io.function.IOSupplier
    public Object get() {
        return this.f184662a;
    }

    /* JADX INFO: renamed from: h */
    public Reader mo162297h(Charset charset) {
        return Files.newBufferedReader(mo162296g(), charset);
    }

    /* JADX INFO: renamed from: i */
    public Writer mo162298i(Charset charset, OpenOption... openOptionArr) {
        return Files.newBufferedWriter(mo162296g(), charset, openOptionArr);
    }

    public String toString() {
        return getClass().getSimpleName() + C14170v8.i.f104246d + this.f184662a.toString() + C14170v8.i.f104248e;
    }
}
