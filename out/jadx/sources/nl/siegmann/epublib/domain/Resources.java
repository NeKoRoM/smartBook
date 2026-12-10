package nl.siegmann.epublib.domain;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nl.siegmann.epublib.service.MediatypeService;
import nl.siegmann.epublib.util.StringUtil;

/* JADX INFO: loaded from: classes12.dex */
public class Resources implements Serializable {

    /* JADX INFO: renamed from: b */
    private int f184253b = 1;

    /* JADX INFO: renamed from: c */
    private Map f184254c = new HashMap();

    /* JADX INFO: renamed from: d */
    private String m161805d(MediaType mediaType, int i3) {
        if (MediatypeService.m161886c(mediaType)) {
            return "image_" + i3 + mediaType.m161772a();
        }
        return "item_" + i3 + mediaType.m161772a();
    }

    /* JADX INFO: renamed from: e */
    private String m161806e(Resource resource) {
        int i3 = this.f184253b;
        if (i3 == Integer.MAX_VALUE) {
            if (this.f184254c.size() == Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Resources contains 2147483647 elements: no new elements can be added");
            }
            i3 = 1;
        }
        String strM161809q = m161809q(resource);
        String string = strM161809q + i3;
        while (m161813c(string)) {
            StringBuilder sb = new StringBuilder();
            sb.append(strM161809q);
            i3++;
            sb.append(i3);
            string = sb.toString();
        }
        this.f184253b = i3;
        return string;
    }

    /* JADX INFO: renamed from: f */
    public static Resource m161807f(Collection collection, MediaType mediaType) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Resource resource = (Resource) it.next();
            if (resource.m161796e() == mediaType) {
                return resource;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private void m161808i(Resource resource) {
        if ((!StringUtil.m161904i(resource.m161793b()) || this.f184254c.containsKey(resource.m161793b())) && StringUtil.m161902g(resource.m161793b())) {
            if (resource.m161796e() == null) {
                throw new IllegalArgumentException("Resource must have either a MediaType or a href");
            }
            String strM161805d = m161805d(resource.m161796e(), 1);
            int i3 = 1;
            while (this.f184254c.containsKey(strM161805d)) {
                i3++;
                strM161805d = m161805d(resource.m161796e(), i3);
            }
            resource.m161799i(strM161805d);
        }
    }

    /* JADX INFO: renamed from: q */
    private String m161809q(Resource resource) {
        return MediatypeService.m161886c(resource.m161796e()) ? "image_" : "item_";
    }

    /* JADX INFO: renamed from: r */
    private String m161810r(String str, Resource resource) {
        if (!StringUtil.m161904i(str) || Character.isJavaIdentifierStart(str.charAt(0))) {
            return str;
        }
        return m161809q(resource) + str;
    }

    /* JADX INFO: renamed from: a */
    public Resource m161811a(Resource resource) {
        m161808i(resource);
        m161815j(resource);
        this.f184254c.put(resource.m161793b(), resource);
        return resource;
    }

    /* JADX INFO: renamed from: b */
    public boolean m161812b(String str) {
        if (StringUtil.m161902g(str)) {
            return false;
        }
        return this.f184254c.containsKey(StringUtil.m161907l(str, '#'));
    }

    /* JADX INFO: renamed from: c */
    public boolean m161813c(String str) {
        if (StringUtil.m161902g(str)) {
            return false;
        }
        Iterator it = this.f184254c.values().iterator();
        while (it.hasNext()) {
            if (str.equals(((Resource) it.next()).m161794c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public Resource m161814g(MediaType mediaType) {
        return m161807f(this.f184254c.values(), mediaType);
    }

    /* JADX INFO: renamed from: j */
    public void m161815j(Resource resource) {
        String strM161794c = resource.m161794c();
        if (StringUtil.m161902g(resource.m161794c())) {
            strM161794c = StringUtil.m161906k(StringUtil.m161908m(resource.m161793b(), '.'), '/');
        }
        String strM161810r = m161810r(strM161794c, resource);
        if (StringUtil.m161902g(strM161810r) || m161813c(strM161810r)) {
            strM161810r = m161806e(resource);
        }
        resource.m161800j(strM161810r);
    }

    /* JADX INFO: renamed from: k */
    public Collection m161816k() {
        return this.f184254c.values();
    }

    /* JADX INFO: renamed from: m */
    public Collection m161817m() {
        return this.f184254c.keySet();
    }

    /* JADX INFO: renamed from: n */
    public Resource m161818n(String str) {
        if (StringUtil.m161902g(str)) {
            return null;
        }
        return (Resource) this.f184254c.get(StringUtil.m161907l(str, '#'));
    }

    /* JADX INFO: renamed from: o */
    public Resource m161819o(String str) {
        if (StringUtil.m161902g(str)) {
            return null;
        }
        for (Resource resource : this.f184254c.values()) {
            if (str.equals(resource.m161794c())) {
                return resource;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public Resource m161820p(String str) {
        Resource resourceM161819o = m161819o(str);
        return resourceM161819o == null ? m161818n(str) : resourceM161819o;
    }

    /* JADX INFO: renamed from: s */
    public Resource m161821s(String str) {
        return (Resource) this.f184254c.remove(str);
    }
}
