package org.lwjgl.sdl;

/** Eagler 26.4 browser emulation of LWJGL SDL3 (generated signatures; see SDLWeb for behaviour). */
public class SDL_RenderEvent {
	private final java.util.HashMap<String, Object> __f = new java.util.HashMap<>();
	public int type() { Object v = this.__f.get("type"); return v == null ? 0 : (Integer) v; }
	public SDL_RenderEvent type(int p0) { this.__f.put("type", p0); return this; }
	public SDL_RenderEvent set(int p0, long p1, int p2) { return this; }
	public SDL_RenderEvent set(SDL_RenderEvent p0) { this.__f.put("set", p0); return this; }
	public static SDL_RenderEvent malloc() { return new SDL_RenderEvent(); }
	public static SDL_RenderEvent calloc() { return new SDL_RenderEvent(); }
	public static SDL_RenderEvent create() { return new SDL_RenderEvent(); }
	public static SDL_RenderEvent create(long p0) { return new SDL_RenderEvent(); }
	public static SDL_RenderEvent.Buffer malloc(int p0) { return new SDL_RenderEvent.Buffer(); }
	public static SDL_RenderEvent.Buffer calloc(int p0) { return new SDL_RenderEvent.Buffer(); }
	public static SDL_RenderEvent.Buffer create(int p0) { return new SDL_RenderEvent.Buffer(); }
	public static SDL_RenderEvent.Buffer create(long p0, int p1) { return new SDL_RenderEvent.Buffer(); }
	public static SDL_RenderEvent malloc(org.lwjgl.system.MemoryStack p0) { return new SDL_RenderEvent(); }
	public static SDL_RenderEvent calloc(org.lwjgl.system.MemoryStack p0) { return new SDL_RenderEvent(); }
	public static SDL_RenderEvent.Buffer malloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_RenderEvent.Buffer(); }
	public static SDL_RenderEvent.Buffer calloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_RenderEvent.Buffer(); }
	public void free() {}
	public void close() {}
	public long address() { return 0L; }
	public static class Buffer implements java.lang.Iterable<SDL_RenderEvent> {
		private final java.util.ArrayList<SDL_RenderEvent> items = new java.util.ArrayList<>();
		public Buffer() {}
		public SDL_RenderEvent get(int i) { while (items.size() <= i) items.add(new SDL_RenderEvent()); return items.get(i); }
		public int remaining() { return items.size(); }
		public int limit() { return items.size(); }
		public int capacity() { return items.size(); }
		public java.util.Iterator<SDL_RenderEvent> iterator() { return items.iterator(); }
		public void free() {}
		public void close() {}
		public int type() { return 0; }
		public SDL_RenderEvent.Buffer type(int p0) { return this; }
	}
}
