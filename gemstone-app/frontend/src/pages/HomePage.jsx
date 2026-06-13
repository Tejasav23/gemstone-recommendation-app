import { Box, Button, Container, Paper, Typography } from '@mui/material';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function HomePage() {
  const { isAuthenticated, isAdmin, username } = useAuth();

  return (
    <Container maxWidth="md">
      <Paper elevation={3} sx={{ p: 4, textAlign: 'center' }}>
        <Typography variant="h3" gutterBottom>
          Gemstone Recommendation
        </Typography>
        <Typography variant="body1" color="text.secondary" sx={{ mb: 4 }}>
          Discover your zodiac gemstone based on your birth date.
        </Typography>

        {isAuthenticated ? (
          <Box sx={{ display: 'flex', gap: 2, justifyContent: 'center', flexWrap: 'wrap' }}>
            <Typography variant="h6" sx={{ width: '100%', mb: 1 }}>
              Welcome, {username}!
            </Typography>
            <Button variant="contained" component={Link} to="/recommend">
              Get Recommendation
            </Button>
            <Button variant="outlined" component={Link} to="/history">
              View History
            </Button>
            {isAdmin && (
              <Button variant="outlined" color="secondary" component={Link} to="/admin">
                Admin Dashboard
              </Button>
            )}
          </Box>
        ) : (
          <Box sx={{ display: 'flex', gap: 2, justifyContent: 'center' }}>
            <Button variant="contained" component={Link} to="/login">
              Login
            </Button>
            <Button variant="outlined" component={Link} to="/signup">
              Sign Up
            </Button>
          </Box>
        )}
      </Paper>
    </Container>
  );
}
