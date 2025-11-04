import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
// import { AuthProvider } from './contexts/AuthContext';
import { AuthProvider } from './context/AuthContext';
// import ProtectedRoute from './components/ProtectedRoute';
import ProtectedRoute from './component/protectedRoute';

import RegisterPage from './pages/RegisterPage';
import LoginPage from './pages/LoginPage';
import AdminDashboard from './pages/AdminDashboard';
import AdminActionLogPage from './pages/AdminActionLogPage';
import JobseekerProfile from './pages/JobseekerProfile';
import JobseekerDashboard from './pages/JobseekerDashboard';
import RecruiterProfile from './pages/RecruiterProfile';
import RecruiterDashboard from './pages/RecruiterDashboard';
import JobPostForm from './pages/JobPostForm';
import JobList from './pages/JobList';
import ApplicationPage from './pages/ApplicationPage';
import PaymentPage from './pages/PaymentPage';
import CoursesPage from './pages/CoursesPage';
import ChatSupportPage from './pages/ChatSupportPage';
import SubscriptionPage from './pages/SubscriptionPage';
import NotFound from './pages/NotFound';

export default function App(){
  return (
    <AuthProvider>
      <Router>
        <Routes>
          <Route path="/" element={<RegisterPage/>} />
          <Route path="/login" element={<LoginPage/>} />

          <Route path="/admin/dashboard" element={<ProtectedRoute roles={["ADMIN"]}><AdminDashboard/></ProtectedRoute>} />
          <Route path="/admin/logs" element={<ProtectedRoute roles={["ADMIN"]}><AdminActionLogPage/></ProtectedRoute>} />

          <Route path="/jobseeker/profile" element={<ProtectedRoute roles={["JOBSEEKER"]}><JobseekerProfile/></ProtectedRoute>} />
          <Route path="/jobseeker/dashboard" element={<ProtectedRoute roles={["JOBSEEKER"]}><JobseekerDashboard/></ProtectedRoute>} />

          <Route path="/recruiter/profile" element={<ProtectedRoute roles={["RECRUITER"]}><RecruiterProfile/></ProtectedRoute>} />
          <Route path="/recruiter/dashboard" element={<ProtectedRoute roles={["RECRUITER"]}><RecruiterDashboard/></ProtectedRoute>} />
          <Route path="/recruiter/post-job" element={<ProtectedRoute roles={["RECRUITER"]}><JobPostForm/></ProtectedRoute>} />

          <Route path="/jobs" element={<JobList/>} />
          <Route path="/application" element={<ProtectedRoute roles={["JOBSEEKER"]}><ApplicationPage/></ProtectedRoute>} />

          <Route path="/payment" element={<ProtectedRoute><PaymentPage/></ProtectedRoute>} />
          <Route path="/courses" element={<ProtectedRoute><CoursesPage/></ProtectedRoute>} />
          <Route path="/chat" element={<ProtectedRoute><ChatSupportPage/></ProtectedRoute>} />
          <Route path="/subscription" element={<ProtectedRoute><SubscriptionPage/></ProtectedRoute>} />

          <Route path="*" element={<NotFound/>} />
        </Routes>
      </Router>
    </AuthProvider>
  );
}
