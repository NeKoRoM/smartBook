package coil.disk;

import coil.p513util.FileSystems;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.FileSystem;
import okio.ForwardingFileSystem;
import okio.Okio;
import okio.Path;
import okio.Sink;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\b\u0007*\u0001[\b\u0000\u0018\u0000 22\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0004]^_`B7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0013J#\u0010!\u001a\u00020\u00112\n\u0010\u001e\u001a\u00060\u001dR\u00020\u00002\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u00020\u001f2\n\u0010&\u001a\u00060%R\u00020\u0000H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010\u0013J\u000f\u0010*\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010\u0013J\u000f\u0010+\u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010$J\u000f\u0010,\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010\u0013J\u000f\u0010-\u001a\u00020\u0011H\u0002¢\u0006\u0004\b-\u0010\u0013J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0017H\u0002¢\u0006\u0004\b/\u0010\u001aJ\r\u00100\u001a\u00020\u0011¢\u0006\u0004\b0\u0010\u0013J\u001e\u00102\u001a\b\u0018\u000101R\u00020\u00002\u0006\u0010.\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b2\u00103J\u001b\u00104\u001a\b\u0018\u00010\u001dR\u00020\u00002\u0006\u0010.\u001a\u00020\u0017¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0011H\u0016¢\u0006\u0004\b6\u0010\u0013J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010\u0015R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010<R\u0014\u0010?\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00109R\u0014\u0010A\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00109R\u0014\u0010C\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00109R8\u0010H\u001a&\u0012\u0004\u0012\u00020\u0017\u0012\b\u0012\u00060%R\u00020\u00000Dj\u0012\u0012\u0004\u0012\u00020\u0017\u0012\b\u0012\u00060%R\u00020\u0000`E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010\u0015R\u0016\u0010P\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010<R\u0018\u0010S\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010+R\u0016\u0010W\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010+R\u0016\u0010X\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010+R\u0016\u0010Y\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010+R\u0016\u0010Z\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010\u0005\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\\¨\u0006a"}, m150671d2 = {"Lcoil/disk/DiskLruCache;", "Ljava/io/Closeable;", "Lokio/Closeable;", "Ljava/io/Flushable;", "Lokio/FileSystem;", "fileSystem", "Lokio/Path;", "directory", "Lkotlinx/coroutines/CoroutineDispatcher;", "cleanupDispatcher", "", "maxSize", "", C14170v8.i.f104237W, "valueCount", "<init>", "(Lokio/FileSystem;Lokio/Path;Lkotlinx/coroutines/CoroutineDispatcher;JII)V", "", "Q", "()V", "Lokio/BufferedSink;", "J", "()Lokio/BufferedSink;", "", "line", "W", "(Ljava/lang/String;)V", "K", "i0", "Lcoil/disk/DiskLruCache$Editor;", "editor", "", "success", "r", "(Lcoil/disk/DiskLruCache$Editor;Z)V", "w", "()Z", "Lcoil/disk/DiskLruCache$Entry;", "entry", "Y", "(Lcoil/disk/DiskLruCache$Entry;)Z", CampaignEx.JSON_KEY_AD_Q, "b0", "Z", "s", "x", C14170v8.h.f104159W, "h0", "v", "Lcoil/disk/DiskLruCache$Snapshot;", "u", "(Ljava/lang/String;)Lcoil/disk/DiskLruCache$Snapshot;", "t", "(Ljava/lang/String;)Lcoil/disk/DiskLruCache$Editor;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "flush", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lokio/Path;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "f", "g", "journalFile", "h", "journalFileTmp", "i", "journalFileBackup", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "j", "Ljava/util/LinkedHashMap;", "lruEntries", "Lkotlinx/coroutines/CoroutineScope;", CampaignEx.JSON_KEY_AD_K, "Lkotlinx/coroutines/CoroutineScope;", "cleanupScope", "l", "size", "m", "operationsSinceRewrite", C13832nb.f102296q, "Lokio/BufferedSink;", "journalWriter", "o", "hasJournalErrors", TtmlNode.TAG_P, "initialized", "closed", "mostRecentTrimFailed", "mostRecentRebuildFailed", "coil/disk/DiskLruCache$fileSystem$1", "Lcoil/disk/DiskLruCache$fileSystem$1;", "Companion", "Editor", "Entry", "Snapshot", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DiskLruCache implements Closeable, Flushable {

    /* JADX INFO: renamed from: v */
    private static final Regex f49989v = new Regex("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Path directory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long maxSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int appVersion;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int valueCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Path journalFile;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Path journalFileTmp;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Path journalFileBackup;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LinkedHashMap lruEntries;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final CoroutineScope cleanupScope;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int operationsSinceRewrite;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private BufferedSink journalWriter;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean hasJournalErrors;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean mostRecentTrimFailed;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean mostRecentRebuildFailed;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final DiskLruCache$fileSystem$1 fileSystem;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0018\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0012J\u0013\u0010\u0015\u001a\b\u0018\u00010\u0014R\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0012R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Lcoil/disk/DiskLruCache$Editor;", "", "Lcoil/disk/DiskLruCache$Entry;", "Lcoil/disk/DiskLruCache;", "entry", "<init>", "(Lcoil/disk/DiskLruCache;Lcoil/disk/DiskLruCache$Entry;)V", "", "success", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)V", "", "index", "Lokio/Path;", "f", "(I)Lokio/Path;", "e", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcoil/disk/DiskLruCache$Snapshot;", "c", "()Lcoil/disk/DiskLruCache$Snapshot;", "a", "Lcoil/disk/DiskLruCache$Entry;", "g", "()Lcoil/disk/DiskLruCache$Entry;", "Z", "closed", "", "[Z", "h", "()[Z", "written", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    public final class Editor {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Entry entry;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean closed;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean[] written;

        public Editor(Entry entry) {
            this.entry = entry;
            this.written = new boolean[DiskLruCache.this.valueCount];
        }

        /* JADX INFO: renamed from: d */
        private final void m42951d(boolean success) {
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                try {
                    if (this.closed) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.m151739e(this.entry.getCurrentEditor(), this)) {
                        diskLruCache.m42944r(this, success);
                    }
                    this.closed = true;
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m42952a() {
            m42951d(false);
        }

        /* JADX INFO: renamed from: b */
        public final void m42953b() {
            m42951d(true);
        }

        /* JADX INFO: renamed from: c */
        public final Snapshot m42954c() {
            Snapshot snapshotM42949u;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                m42953b();
                snapshotM42949u = diskLruCache.m42949u(this.entry.getKey());
            }
            return snapshotM42949u;
        }

        /* JADX INFO: renamed from: e */
        public final void m42955e() {
            if (Intrinsics.m151739e(this.entry.getCurrentEditor(), this)) {
                this.entry.m42971m(true);
            }
        }

        /* JADX INFO: renamed from: f */
        public final Path m42956f(int index) {
            Path path;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                if (this.closed) {
                    throw new IllegalStateException("editor is closed");
                }
                this.written[index] = true;
                Object obj = this.entry.getDirtyFiles().get(index);
                FileSystems.m43326a(diskLruCache.fileSystem, (Path) obj);
                path = (Path) obj;
            }
            return path;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Entry getEntry() {
            return this.entry;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean[] getWritten() {
            return this.written;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u000fR\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR'\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0013\u0010\"R'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b \u0010\"R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R(\u00105\u001a\b\u0018\u000100R\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u00101\u001a\u0004\b\u0018\u00102\"\u0004\b3\u00104R\"\u0010;\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00107\u001a\u0004\b,\u00108\"\u0004\b9\u0010:¨\u0006<"}, m150671d2 = {"Lcoil/disk/DiskLruCache$Entry;", "", "", C14170v8.h.f104159W, "<init>", "(Lcoil/disk/DiskLruCache;Ljava/lang/String;)V", "", "strings", "", "j", "(Ljava/util/List;)V", "Lokio/BufferedSink;", "writer", "o", "(Lokio/BufferedSink;)V", "Lcoil/disk/DiskLruCache$Snapshot;", "Lcoil/disk/DiskLruCache;", C13832nb.f102296q, "()Lcoil/disk/DiskLruCache$Snapshot;", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[J", "e", "()[J", "lengths", "Ljava/util/ArrayList;", "Lokio/Path;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "cleanFiles", "dirtyFiles", "", "Z", "g", "()Z", "l", "(Z)V", "readable", "f", "h", "m", "zombie", "Lcoil/disk/DiskLruCache$Editor;", "Lcoil/disk/DiskLruCache$Editor;", "()Lcoil/disk/DiskLruCache$Editor;", "i", "(Lcoil/disk/DiskLruCache$Editor;)V", "currentEditor", "", "I", "()I", CampaignEx.JSON_KEY_AD_K, "(I)V", "lockingSnapshotCount", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    public final class Entry {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long[] lengths;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final ArrayList cleanFiles;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final ArrayList dirtyFiles;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private boolean readable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private boolean zombie;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private Editor currentEditor;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private int lockingSnapshotCount;

        public Entry(String str) {
            this.key = str;
            this.lengths = new long[DiskLruCache.this.valueCount];
            this.cleanFiles = new ArrayList(DiskLruCache.this.valueCount);
            this.dirtyFiles = new ArrayList(DiskLruCache.this.valueCount);
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            int i3 = DiskLruCache.this.valueCount;
            for (int i4 = 0; i4 < i3; i4++) {
                sb.append(i4);
                this.cleanFiles.add(DiskLruCache.this.directory.resolve(sb.toString()));
                sb.append(".tmp");
                this.dirtyFiles.add(DiskLruCache.this.directory.resolve(sb.toString()));
                sb.setLength(length);
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ArrayList getCleanFiles() {
            return this.cleanFiles;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Editor getCurrentEditor() {
            return this.currentEditor;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ArrayList getDirtyFiles() {
            return this.dirtyFiles;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long[] getLengths() {
            return this.lengths;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getLockingSnapshotCount() {
            return this.lockingSnapshotCount;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getReadable() {
            return this.readable;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getZombie() {
            return this.zombie;
        }

        /* JADX INFO: renamed from: i */
        public final void m42967i(Editor editor) {
            this.currentEditor = editor;
        }

        /* JADX INFO: renamed from: j */
        public final void m42968j(List strings) throws IOException {
            if (strings.size() != DiskLruCache.this.valueCount) {
                throw new IOException("unexpected journal line: " + strings);
            }
            try {
                int size = strings.size();
                for (int i3 = 0; i3 < size; i3++) {
                    this.lengths[i3] = Long.parseLong((String) strings.get(i3));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + strings);
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m42969k(int i3) {
            this.lockingSnapshotCount = i3;
        }

        /* JADX INFO: renamed from: l */
        public final void m42970l(boolean z2) {
            this.readable = z2;
        }

        /* JADX INFO: renamed from: m */
        public final void m42971m(boolean z2) {
            this.zombie = z2;
        }

        /* JADX INFO: renamed from: n */
        public final Snapshot m42972n() {
            if (!this.readable || this.currentEditor != null || this.zombie) {
                return null;
            }
            ArrayList arrayList = this.cleanFiles;
            DiskLruCache diskLruCache = DiskLruCache.this;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (!diskLruCache.fileSystem.exists((Path) arrayList.get(i3))) {
                    try {
                        diskLruCache.m42924Y(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.lockingSnapshotCount++;
            return DiskLruCache.this.new Snapshot(this);
        }

        /* JADX INFO: renamed from: o */
        public final void m42973o(BufferedSink writer) throws IOException {
            for (long j3 : this.lengths) {
                writer.writeByte(32).writeDecimalLong(j3);
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0005\u001a\u00060\u0003R\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcoil/disk/DiskLruCache$Snapshot;", "Ljava/io/Closeable;", "Lokio/Closeable;", "Lcoil/disk/DiskLruCache$Entry;", "Lcoil/disk/DiskLruCache;", "entry", "<init>", "(Lcoil/disk/DiskLruCache;Lcoil/disk/DiskLruCache$Entry;)V", "", "index", "Lokio/Path;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Lokio/Path;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "Lcoil/disk/DiskLruCache$Editor;", "a", "()Lcoil/disk/DiskLruCache$Editor;", "Lcoil/disk/DiskLruCache$Entry;", "getEntry", "()Lcoil/disk/DiskLruCache$Entry;", "", "c", "Z", "closed", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    public final class Snapshot implements Closeable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Entry entry;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean closed;

        public Snapshot(Entry entry) {
            this.entry = entry;
        }

        /* JADX INFO: renamed from: a */
        public final Editor m42974a() {
            Editor editorM42948t;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                close();
                editorM42948t = diskLruCache.m42948t(this.entry.getKey());
            }
            return editorM42948t;
        }

        /* JADX INFO: renamed from: b */
        public final Path m42975b(int index) {
            if (this.closed) {
                throw new IllegalStateException("snapshot is closed");
            }
            return (Path) this.entry.getCleanFiles().get(index);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                try {
                    Entry entry = this.entry;
                    entry.m42969k(entry.getLockingSnapshotCount() - 1);
                    if (this.entry.getLockingSnapshotCount() == 0 && this.entry.getZombie()) {
                        diskLruCache.m42924Y(this.entry);
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v9, types: [coil.disk.DiskLruCache$fileSystem$1] */
    public DiskLruCache(final FileSystem fileSystem, Path path, CoroutineDispatcher coroutineDispatcher, long j3, int i3, int i4) {
        this.directory = path;
        this.maxSize = j3;
        this.appVersion = i3;
        this.valueCount = i4;
        if (j3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i4 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.journalFile = path.resolve("journal");
        this.journalFileTmp = path.resolve("journal.tmp");
        this.journalFileBackup = path.resolve("journal.bkp");
        this.lruEntries = new LinkedHashMap(0, 0.75f, true);
        this.cleanupScope = CoroutineScopeKt.m158407a(SupervisorKt.m158647b(null, 1, null).plus(coroutineDispatcher.m158393w0(1)));
        this.fileSystem = new ForwardingFileSystem(fileSystem) { // from class: coil.disk.DiskLruCache$fileSystem$1
            @Override // okio.ForwardingFileSystem, okio.FileSystem
            public Sink sink(Path file, boolean mustCreate) throws IOException {
                Path pathParent = file.parent();
                if (pathParent != null) {
                    createDirectories(pathParent);
                }
                return super.sink(file, mustCreate);
            }
        };
    }

    /* JADX INFO: renamed from: J */
    private final BufferedSink m42920J() {
        return Okio.buffer(new FaultHidingSink(appendingSink(this.journalFile), new Function1<IOException, Unit>() { // from class: coil.disk.DiskLruCache$newJournalWriter$faultHidingSink$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((IOException) obj);
                return Unit.f175455a;
            }

            public final void invoke(IOException iOException) {
                this.f50026g.hasJournalErrors = true;
            }
        }));
    }

    /* JADX INFO: renamed from: K */
    private final void m42921K() throws IOException {
        Iterator it = this.lruEntries.values().iterator();
        long j3 = 0;
        while (it.hasNext()) {
            Entry entry = (Entry) it.next();
            int i3 = 0;
            if (entry.getCurrentEditor() == null) {
                int i4 = this.valueCount;
                while (i3 < i4) {
                    j3 += entry.getLengths()[i3];
                    i3++;
                }
            } else {
                entry.m42967i(null);
                int i5 = this.valueCount;
                while (i3 < i5) {
                    delete((Path) entry.getCleanFiles().get(i3));
                    delete((Path) entry.getDirtyFiles().get(i3));
                    i3++;
                }
                it.remove();
            }
        }
        this.size = j3;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX INFO: renamed from: Q */
    private final void m42922Q() throws Throwable {
        Unit unit;
        BufferedSource bufferedSourceBuffer = Okio.buffer(source(this.journalFile));
        Throwable th = null;
        try {
            String utf8LineStrict = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict2 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict3 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict4 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict5 = bufferedSourceBuffer.readUtf8LineStrict();
            if (!Intrinsics.m151739e("libcore.io.DiskLruCache", utf8LineStrict) || !Intrinsics.m151739e("1", utf8LineStrict2) || !Intrinsics.m151739e(String.valueOf(this.appVersion), utf8LineStrict3) || !Intrinsics.m151739e(String.valueOf(this.valueCount), utf8LineStrict4) || utf8LineStrict5.length() > 0) {
                throw new IOException("unexpected journal header: [" + utf8LineStrict + ", " + utf8LineStrict2 + ", " + utf8LineStrict3 + ", " + utf8LineStrict4 + ", " + utf8LineStrict5 + ']');
            }
            int i3 = 0;
            while (true) {
                try {
                    m42923W(bufferedSourceBuffer.readUtf8LineStrict());
                    i3++;
                } catch (EOFException unused) {
                    this.operationsSinceRewrite = i3 - this.lruEntries.size();
                    if (bufferedSourceBuffer.exhausted()) {
                        this.journalWriter = m42920J();
                    } else {
                        m42936i0();
                    }
                    unit = Unit.f175455a;
                    if (bufferedSourceBuffer != null) {
                        try {
                            bufferedSourceBuffer.close();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (th == null) {
                        throw th;
                    }
                    Intrinsics.m151741g(unit);
                }
            }
        } catch (Throwable th3) {
            if (bufferedSourceBuffer != null) {
                try {
                    bufferedSourceBuffer.close();
                } catch (Throwable th4) {
                    ExceptionsKt.m150662a(th3, th4);
                }
            }
            th = th3;
            unit = null;
            if (th == null) {
                throw th;
            }
            Intrinsics.m151741g(unit);
        }
    }

    /* JADX INFO: renamed from: W */
    private final void m42923W(String line) throws IOException {
        String strSubstring;
        int iJ0 = StringsKt.m158033j0(line, ' ', 0, false, 6, null);
        if (iJ0 == -1) {
            throw new IOException("unexpected journal line: " + line);
        }
        int i3 = iJ0 + 1;
        int iJ1 = StringsKt.m158033j0(line, ' ', i3, false, 4, null);
        if (iJ1 == -1) {
            strSubstring = line.substring(i3);
            Intrinsics.m151743i(strSubstring, "substring(...)");
            if (iJ0 == 6 && StringsKt.m157971R(line, "REMOVE", false, 2, null)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = line.substring(i3, iJ1);
            Intrinsics.m151743i(strSubstring, "substring(...)");
        }
        LinkedHashMap linkedHashMap = this.lruEntries;
        Object entry = linkedHashMap.get(strSubstring);
        if (entry == null) {
            entry = new Entry(strSubstring);
            linkedHashMap.put(strSubstring, entry);
        }
        Entry entry2 = (Entry) entry;
        if (iJ1 != -1 && iJ0 == 5 && StringsKt.m157971R(line, "CLEAN", false, 2, null)) {
            String strSubstring2 = line.substring(iJ1 + 1);
            Intrinsics.m151743i(strSubstring2, "substring(...)");
            List listN0 = StringsKt.m157994N0(strSubstring2, new char[]{' '}, false, 0, 6, null);
            entry2.m42970l(true);
            entry2.m42967i(null);
            entry2.m42968j(listN0);
            return;
        }
        if (iJ1 == -1 && iJ0 == 5 && StringsKt.m157971R(line, "DIRTY", false, 2, null)) {
            entry2.m42967i(new Editor(entry2));
            return;
        }
        if (iJ1 == -1 && iJ0 == 4 && StringsKt.m157971R(line, "READ", false, 2, null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + line);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final boolean m42924Y(Entry entry) throws IOException {
        BufferedSink bufferedSink;
        if (entry.getLockingSnapshotCount() > 0 && (bufferedSink = this.journalWriter) != null) {
            bufferedSink.writeUtf8("DIRTY");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(entry.getKey());
            bufferedSink.writeByte(10);
            bufferedSink.flush();
        }
        if (entry.getLockingSnapshotCount() > 0 || entry.getCurrentEditor() != null) {
            entry.m42971m(true);
            return true;
        }
        int i3 = this.valueCount;
        for (int i4 = 0; i4 < i3; i4++) {
            delete((Path) entry.getCleanFiles().get(i4));
            this.size -= entry.getLengths()[i4];
            entry.getLengths()[i4] = 0;
        }
        this.operationsSinceRewrite++;
        BufferedSink bufferedSink2 = this.journalWriter;
        if (bufferedSink2 != null) {
            bufferedSink2.writeUtf8("REMOVE");
            bufferedSink2.writeByte(32);
            bufferedSink2.writeUtf8(entry.getKey());
            bufferedSink2.writeByte(10);
        }
        this.lruEntries.remove(entry.getKey());
        if (m42946w()) {
            m42947x();
        }
        return true;
    }

    /* JADX INFO: renamed from: Z */
    private final boolean m42925Z() throws IOException {
        for (Entry entry : this.lruEntries.values()) {
            if (!entry.getZombie()) {
                m42924Y(entry);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public final void m42928b0() {
        while (this.size > this.maxSize) {
            if (!m42925Z()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    /* JADX INFO: renamed from: h0 */
    private final void m42934h0(String key) {
        if (f49989v.m157911i(key)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + key + '\"').toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final synchronized void m42936i0() {
        Unit unit;
        try {
            BufferedSink bufferedSink = this.journalWriter;
            if (bufferedSink != null) {
                bufferedSink.close();
            }
            BufferedSink bufferedSinkBuffer = Okio.buffer(sink(this.journalFileTmp, false));
            Throwable th = null;
            try {
                bufferedSinkBuffer.writeUtf8("libcore.io.DiskLruCache").writeByte(10);
                bufferedSinkBuffer.writeUtf8("1").writeByte(10);
                bufferedSinkBuffer.writeDecimalLong(this.appVersion).writeByte(10);
                bufferedSinkBuffer.writeDecimalLong(this.valueCount).writeByte(10);
                bufferedSinkBuffer.writeByte(10);
                for (Entry entry : this.lruEntries.values()) {
                    if (entry.getCurrentEditor() != null) {
                        bufferedSinkBuffer.writeUtf8("DIRTY");
                        bufferedSinkBuffer.writeByte(32);
                        bufferedSinkBuffer.writeUtf8(entry.getKey());
                        bufferedSinkBuffer.writeByte(10);
                    } else {
                        bufferedSinkBuffer.writeUtf8("CLEAN");
                        bufferedSinkBuffer.writeByte(32);
                        bufferedSinkBuffer.writeUtf8(entry.getKey());
                        entry.m42973o(bufferedSinkBuffer);
                        bufferedSinkBuffer.writeByte(10);
                    }
                }
                unit = Unit.f175455a;
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th4) {
                        ExceptionsKt.m150662a(th3, th4);
                    }
                }
                unit = null;
                th = th3;
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.m151741g(unit);
            if (exists(this.journalFile)) {
                atomicMove(this.journalFile, this.journalFileBackup);
                atomicMove(this.journalFileTmp, this.journalFile);
                delete(this.journalFileBackup);
            } else {
                atomicMove(this.journalFileTmp, this.journalFile);
            }
            this.journalWriter = m42920J();
            this.operationsSinceRewrite = 0;
            this.hasJournalErrors = false;
            this.mostRecentRebuildFailed = false;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    /* JADX INFO: renamed from: q */
    private final void m42943q() {
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final synchronized void m42944r(Editor editor, boolean success) {
        Entry entry = editor.getEntry();
        if (!Intrinsics.m151739e(entry.getCurrentEditor(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        int i3 = 0;
        if (!success || entry.getZombie()) {
            int i4 = this.valueCount;
            while (i3 < i4) {
                delete((Path) entry.getDirtyFiles().get(i3));
                i3++;
            }
        } else {
            int i5 = this.valueCount;
            for (int i6 = 0; i6 < i5; i6++) {
                if (editor.getWritten()[i6] && !exists((Path) entry.getDirtyFiles().get(i6))) {
                    editor.m42952a();
                    return;
                }
            }
            int i7 = this.valueCount;
            while (i3 < i7) {
                Path path = (Path) entry.getDirtyFiles().get(i3);
                Path path2 = (Path) entry.getCleanFiles().get(i3);
                if (exists(path)) {
                    atomicMove(path, path2);
                } else {
                    FileSystems.m43326a(this.fileSystem, (Path) entry.getCleanFiles().get(i3));
                }
                long j3 = entry.getLengths()[i3];
                Long size = metadata(path2).getSize();
                long jLongValue = size != null ? size.longValue() : 0L;
                entry.getLengths()[i3] = jLongValue;
                this.size = (this.size - j3) + jLongValue;
                i3++;
            }
        }
        entry.m42967i(null);
        if (entry.getZombie()) {
            m42924Y(entry);
            return;
        }
        this.operationsSinceRewrite++;
        BufferedSink bufferedSink = this.journalWriter;
        Intrinsics.m151741g(bufferedSink);
        if (success || entry.getReadable()) {
            entry.m42970l(true);
            bufferedSink.writeUtf8("CLEAN");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(entry.getKey());
            entry.m42973o(bufferedSink);
            bufferedSink.writeByte(10);
        } else {
            this.lruEntries.remove(entry.getKey());
            bufferedSink.writeUtf8("REMOVE");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(entry.getKey());
            bufferedSink.writeByte(10);
        }
        bufferedSink.flush();
        if (this.size > this.maxSize || m42946w()) {
            m42947x();
        }
    }

    /* JADX INFO: renamed from: s */
    private final void m42945s() throws IOException {
        close();
        FileSystems.m43327b(this.fileSystem, this.directory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final boolean m42946w() {
        return this.operationsSinceRewrite >= 2000;
    }

    /* JADX INFO: renamed from: x */
    private final void m42947x() {
        BuildersKt__Builders_commonKt.m158294d(this.cleanupScope, null, null, new DiskLruCache$launchCleanup$1(this, null), 3, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.initialized && !this.closed) {
                for (Entry entry : (Entry[]) this.lruEntries.values().toArray(new Entry[0])) {
                    Editor currentEditor = entry.getCurrentEditor();
                    if (currentEditor != null) {
                        currentEditor.m42955e();
                    }
                }
                m42928b0();
                CoroutineScopeKt.m158412f(this.cleanupScope, null, 1, null);
                BufferedSink bufferedSink = this.journalWriter;
                Intrinsics.m151741g(bufferedSink);
                bufferedSink.close();
                this.journalWriter = null;
                this.closed = true;
                return;
            }
            this.closed = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.initialized) {
            m42943q();
            m42928b0();
            BufferedSink bufferedSink = this.journalWriter;
            Intrinsics.m151741g(bufferedSink);
            bufferedSink.flush();
        }
    }

    /* JADX INFO: renamed from: t */
    public final synchronized Editor m42948t(String key) {
        m42943q();
        m42934h0(key);
        m42950v();
        Entry entry = (Entry) this.lruEntries.get(key);
        if ((entry != null ? entry.getCurrentEditor() : null) != null) {
            return null;
        }
        if (entry != null && entry.getLockingSnapshotCount() != 0) {
            return null;
        }
        if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
            BufferedSink bufferedSink = this.journalWriter;
            Intrinsics.m151741g(bufferedSink);
            bufferedSink.writeUtf8("DIRTY");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(key);
            bufferedSink.writeByte(10);
            bufferedSink.flush();
            if (this.hasJournalErrors) {
                return null;
            }
            if (entry == null) {
                entry = new Entry(key);
                this.lruEntries.put(key, entry);
            }
            Editor editor = new Editor(entry);
            entry.m42967i(editor);
            return editor;
        }
        m42947x();
        return null;
    }

    /* JADX INFO: renamed from: u */
    public final synchronized Snapshot m42949u(String key) {
        Snapshot snapshotM42972n;
        m42943q();
        m42934h0(key);
        m42950v();
        Entry entry = (Entry) this.lruEntries.get(key);
        if (entry != null && (snapshotM42972n = entry.m42972n()) != null) {
            this.operationsSinceRewrite++;
            BufferedSink bufferedSink = this.journalWriter;
            Intrinsics.m151741g(bufferedSink);
            bufferedSink.writeUtf8("READ");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(key);
            bufferedSink.writeByte(10);
            if (m42946w()) {
                m42947x();
            }
            return snapshotM42972n;
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final synchronized void m42950v() {
        try {
            if (this.initialized) {
                return;
            }
            delete(this.journalFileTmp);
            if (exists(this.journalFileBackup)) {
                if (exists(this.journalFile)) {
                    delete(this.journalFileBackup);
                } else {
                    atomicMove(this.journalFileBackup, this.journalFile);
                }
            }
            if (exists(this.journalFile)) {
                try {
                    m42922Q();
                    m42921K();
                    this.initialized = true;
                    return;
                } catch (IOException unused) {
                    try {
                        m42945s();
                        this.closed = false;
                        m42936i0();
                        this.initialized = true;
                    } catch (Throwable th) {
                        this.closed = false;
                        throw th;
                    }
                }
            }
            m42936i0();
            this.initialized = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
