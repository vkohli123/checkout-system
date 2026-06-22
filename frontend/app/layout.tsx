import "./globals.css"; import { Navbar } from "@/components/navbar";
export const metadata={title:"EventFlow Checkout",description:"Event-driven checkout system"};
export default function RootLayout({children}:{children:React.ReactNode}){return <html lang="en" className="dark"><body><Navbar/><main>{children}</main></body></html>}
