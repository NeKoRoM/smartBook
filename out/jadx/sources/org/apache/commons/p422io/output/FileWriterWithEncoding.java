package org.apache.commons.p422io.output;

import com.json.C14170v8;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.Objects;
import org.apache.commons.p422io.Charsets;
import org.apache.commons.p422io.FileUtils;
import org.apache.commons.p422io.IOUtils;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes10.dex */
public class FileWriterWithEncoding extends ProxyWriter {

    /* JADX INFO: loaded from: classes12.dex */
    public static class Builder extends AbstractStreamBuilder<FileWriterWithEncoding, Builder> {

        /* JADX INFO: renamed from: k */
        private boolean f185193k;

        /* JADX INFO: renamed from: l */
        private CharsetEncoder f185194l;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public FileWriterWithEncoding get() {
            if (this.f185194l != null && m162311l() != null && !this.f185194l.charset().equals(m162311l())) {
                throw new IllegalStateException(String.format("Mismatched Charset(%s) and CharsetEncoder(%s)", m162311l(), this.f185194l.charset()));
            }
            Object objM162311l = this.f185194l;
            if (objM162311l == null) {
                objM162311l = m162311l();
            }
            return new FileWriterWithEncoding(FileWriterWithEncoding.m162903e(m162301b().mo162293d(), objM162311l, this.f185193k));
        }
    }

    private FileWriterWithEncoding(OutputStreamWriter outputStreamWriter) {
        super(outputStreamWriter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:30:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static OutputStreamWriter m162903e(File file, Object obj, boolean z2) throws Throwable {
        Objects.requireNonNull(file, C14170v8.h.f104164b);
        boolean zExists = file.exists();
        try {
            OutputStream outputStreamM162218q = FileUtils.m162218q(file, z2);
            if (obj != null && !(obj instanceof Charset)) {
                return obj instanceof CharsetEncoder ? new OutputStreamWriter(outputStreamM162218q, (CharsetEncoder) obj) : new OutputStreamWriter(outputStreamM162218q, (String) obj);
            }
            return new OutputStreamWriter(outputStreamM162218q, Charsets.m162179a((Charset) obj));
        } catch (IOException e3) {
            e = e3;
            try {
                IOUtils.m162258h(null);
            } catch (IOException e4) {
                e.addSuppressed(e4);
            }
            if (!zExists) {
                throw e;
            }
            FileUtils.m162206e(file);
            throw e;
        } catch (RuntimeException e5) {
            e = e5;
            IOUtils.m162258h(null);
            if (!zExists) {
                throw e;
            }
            FileUtils.m162206e(file);
            throw e;
        }
    }
}
