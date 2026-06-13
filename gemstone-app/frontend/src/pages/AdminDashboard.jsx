import { useEffect, useState } from 'react';
import {
  Alert,
  Box,
  Button,
  Container,
  Divider,
  Paper,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  TextField,
  Typography,
} from '@mui/material';
import api from '../api/axios';

export default function AdminDashboard() {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [createMessage, setCreateMessage] = useState('');
  const [createError, setCreateError] = useState('');
  const [history, setHistory] = useState([]);
  const [historyError, setHistoryError] = useState('');
  const [loading, setLoading] = useState(false);

  const fetchAllHistory = async () => {
    try {
      const response = await api.get('/history/all');
      setHistory(response.data);
      setHistoryError('');
    } catch (err) {
      setHistoryError(err.response?.data?.message || 'Failed to load all histories.');
    }
  };

  useEffect(() => {
    fetchAllHistory();
  }, []);

  const handleCreateAdmin = async (event) => {
    event.preventDefault();
    setCreateMessage('');
    setCreateError('');
    setLoading(true);

    try {
      const response = await api.post('/admin/create', { username, password });
      setCreateMessage(response.data);
      setUsername('');
      setPassword('');
    } catch (err) {
      setCreateError(err.response?.data?.message || 'Failed to create admin.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <Container maxWidth="lg">
      <Paper elevation={3} sx={{ p: 4, mb: 4 }}>
        <Typography variant="h4" gutterBottom>
          Admin Dashboard
        </Typography>

        <Typography variant="h6" gutterBottom>
          Create Admin
        </Typography>

        {createMessage && (
          <Alert severity="success" sx={{ mb: 2 }}>
            {createMessage}
          </Alert>
        )}

        {createError && (
          <Alert severity="error" sx={{ mb: 2 }}>
            {createError}
          </Alert>
        )}

        <Box component="form" onSubmit={handleCreateAdmin} sx={{ mb: 4, maxWidth: 400 }}>
          <TextField
            fullWidth
            label="Username"
            margin="normal"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            required
          />
          <TextField
            fullWidth
            label="Password"
            type="password"
            margin="normal"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />
          <Button type="submit" variant="contained" disabled={loading}>
            {loading ? 'Creating...' : 'Create Admin'}
          </Button>
        </Box>

        <Divider sx={{ my: 3 }} />

        <Typography variant="h6" gutterBottom>
          All Recommendation Histories
        </Typography>

        {historyError && (
          <Alert severity="error" sx={{ mb: 2 }}>
            {historyError}
          </Alert>
        )}

        {history.length === 0 ? (
          <Typography color="text.secondary">No history records found.</Typography>
        ) : (
          <TableContainer>
            <Table>
              <TableHead>
                <TableRow>
                  <TableCell>User</TableCell>
                  <TableCell>Birth Date</TableCell>
                  <TableCell>Zodiac Sign</TableCell>
                  <TableCell>Gemstone</TableCell>
                </TableRow>
              </TableHead>
              <TableBody>
                {history.map((item) => (
                  <TableRow key={item.id}>
                    <TableCell>{item.userName}</TableCell>
                    <TableCell>{item.birthDate}</TableCell>
                    <TableCell>{item.zodiacSign}</TableCell>
                    <TableCell>{item.gemstone}</TableCell>
                  </TableRow>
                ))}
              </TableBody>
            </Table>
          </TableContainer>
        )}
      </Paper>
    </Container>
  );
}
