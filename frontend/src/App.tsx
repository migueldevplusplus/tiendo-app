import { Routes, Route } from "react-router"
import StorePage from "./pages/StorePage.tsx"
import LoginPage from "./pages/LoginPage.tsx";

function App() {
  return (
    <Routes>
      <Route path="/login" element={<LoginPage />}></Route>
      <Route path="/:slug" element={<StorePage />}></Route>
    </Routes>
  );
}

export default App
