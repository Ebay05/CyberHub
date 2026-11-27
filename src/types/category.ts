export interface NewsCategory {
  id: string;
  label: string;
  icon: string;
}

export const newsCategories: Record<string, NewsCategory[]> = {
  polska: [
    { id: "all", label: "Wszystkie", icon: "newspaper" },
    { id: "politics", label: "Polityka", icon: "landmark" },
    { id: "economy", label: "Gospodarka", icon: "chart-no-axes-combined" },
    { id: "technology", label: "Technologia", icon: "cpu" },
    { id: "science", label: "Nauka", icon: "flask-conical" },
    { id: "security", label: "Bezpieczeństwo", icon: "shield" },
    { id: "law", label: "Prawo", icon: "scale" },
  ],
  cyber: [
    { id: "all", label: "Wszystkie", icon: "newspaper" },
    { id: "cve", label: "Nowe podatności", icon: "alert-triangle" },
    { id: "exploits", label: "Exploity i PoC", icon: "bug" },
    { id: "malware", label: "Malware", icon: "skull" },
    { id: "incidents", label: "Cyberataki", icon: "crosshair" },
    { id: "threat-intel", label: "Threat Intelligence", icon: "network" },
    { id: "cert", label: "CERT / CSIRT", icon: "shield-check" },
    { id: "advisories", label: "Security Advisories", icon: "code" },
    { id: "ai-security", label: "AI Security", icon: "brain-circuit" },
    { id: "systems", label: "Systemy i infrastruktura", icon: "server" },
    { id: "web-security", label: "Web Security", icon: "globe" },
  ],
};
